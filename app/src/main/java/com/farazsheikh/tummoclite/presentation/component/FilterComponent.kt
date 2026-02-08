package com.farazsheikh.tummoclite.presentation.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.farazsheikh.tummoclite.R
import com.farazsheikh.tummoclite.ui.theme.ButtonColorPrimary
import com.farazsheikh.tummoclite.ui.theme.FilterDialogColor
import com.farazsheikh.tummoclite.ui.theme.TextColorPrimary

@Composable
fun FilterComponent(
    brandList: List<Pair<String, Boolean>>,
    fuelTypeList: List<Pair<String, Boolean>>,
    onCloseEvent: () -> Unit,
    onBrandFilterEvent : (brandFilter : String) -> Unit,
    onFuelTypeFilterEvent : (fuelTypeFilter : String) -> Unit,
    onApplyFilterEvent: () -> Unit,
    onClearEvent: () -> Unit
) {
    var innerLayoutState by remember {
        mutableStateOf(true)
    }

    var recompositionKey by remember {
        mutableStateOf("")
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(enabled = false, onClick = {}),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(.8F)
                .fillMaxHeight(.7F)
                .clip(RoundedCornerShape(10.dp)),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Filter",
                        style = TextStyle(
                            color = Color.Black,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                    IconButton(onClick = { onCloseEvent() }) {
                        Icon(imageVector = Icons.Default.Clear, contentDescription = "Close")
                    }
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(.8F)
                ) {

                    Row(modifier = Modifier.fillMaxSize()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth(.3F)
                                .fillMaxHeight()
                        ) {
                            Text(
                                modifier = Modifier
                                    .padding(vertical = 20.dp, horizontal = 14.dp)
                                    .fillMaxWidth()
                                    .clickable {
                                        innerLayoutState = true
                                    },
                                text = "Brand",
                                style = TextStyle(
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.W700,
                                    color = if (innerLayoutState) TextColorPrimary else Color.Black
                                ),
                                textAlign = TextAlign.Start
                            )
                            Text(
                                modifier = Modifier
                                    .padding(vertical = 20.dp, horizontal = 14.dp)
                                    .fillMaxWidth()
                                    .clickable {
                                        innerLayoutState = false
                                    },
                                text = "Fuel Type",
                                style = TextStyle(
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.W700,
                                    color = if (!innerLayoutState) TextColorPrimary else Color.Black
                                ),
                                textAlign = TextAlign.Start
                            )
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(color = FilterDialogColor)
                        ) {
                            if (innerLayoutState) {

                                    LazyColumn(
                                        modifier = Modifier.fillMaxSize(),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        items(count = brandList.size) { index ->
                                            Row(
                                                modifier = Modifier
                                                    .padding(horizontal = 24.dp, vertical = 12.dp)
                                                    .fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(text = brandList[index].first, style = TextStyle(fontSize = 12.sp))

                                                IconButton(onClick = {
                                                    recompositionKey = "recompose ${System.currentTimeMillis()}"
                                                    onBrandFilterEvent(brandList[index].first)
                                                }) {
                                                    key(recompositionKey) {
                                                        if (brandList[index].second) {
                                                            Image(
                                                                modifier = Modifier.size(14.dp),
                                                                painter = painterResource(R.drawable.ic_checkbox_filled),
                                                                contentDescription = "Check Box Filled"
                                                            )
                                                        } else {
                                                            Image(
                                                                modifier = Modifier.size(14.dp),
                                                                painter = painterResource(R.drawable.ic_checkbox_outlined),
                                                                contentDescription = "Check Box Outlined"
                                                            )
                                                        }

                                                    }

                                                }
                                            }
                                            HorizontalDivider(modifier = Modifier.fillMaxWidth(.9F), thickness = 1.dp, color = Color.Gray)
                                        }

                                }
                            } else {
                                    LazyColumn(
                                        modifier = Modifier.fillMaxSize(),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        items(fuelTypeList.size) { index ->
                                            Row(
                                                modifier = Modifier
                                                    .padding(horizontal = 24.dp, vertical = 12.dp)
                                                    .fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(text = fuelTypeList[index].first, style = TextStyle(fontSize = 12.sp))

                                                IconButton(onClick = {
                                                    recompositionKey = "recompose ${System.currentTimeMillis()}"
                                                    onFuelTypeFilterEvent(fuelTypeList[index].first)
                                                }) {
                                                    key(recompositionKey) {
                                                        if (fuelTypeList[index].second) {
                                                            Image(
                                                                modifier = Modifier.size(14.dp),
                                                                painter = painterResource(R.drawable.ic_checkbox_filled),
                                                                contentDescription = "Check Box Filled"
                                                            )
                                                        } else {
                                                            Image(
                                                                modifier = Modifier.size(14.dp),
                                                                painter = painterResource(R.drawable.ic_checkbox_outlined),
                                                                contentDescription = "Check Box Outlined"
                                                            )
                                                        }
                                                    }
                                                }
                                            }
                                            HorizontalDivider(modifier = Modifier.fillMaxWidth(.9F), thickness = 1.dp, color = Color.Gray)
                                        }
                                    }

                            }
                        }
                    }

                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                ) {
                    CustomButton(
                        layoutWeight = .5F,
                        buttonTextValue = "Clear all",
                        isFilled = false,
                        color = Color.White,
                        onButtonClickEvent = {
                            onClearEvent()
                        }
                    )

                    CustomButton(
                        layoutWeight = 1F,
                        buttonTextValue = "Apply",
                        isFilled = true,
                        color = ButtonColorPrimary,
                        onButtonClickEvent = {
                            onApplyFilterEvent()
                        }
                    )
                }
            }

        }
    }
}