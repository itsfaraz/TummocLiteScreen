package com.farazsheikh.tummoclite.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.W500
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.farazsheikh.tummoclite.ui.theme.ButtonColorPrimary
import com.farazsheikh.tummoclite.ui.theme.FilterDialogColor
import com.farazsheikh.tummoclite.ui.theme.TextColorPrimary

@Composable
fun CustomRadioPickerComponent(
    pickerTitle : String,
    pickerItemList : List<String>,
    selectedPickerItem : String,
    onCloseEvent : () -> Unit,
    onPickerItemSelected : (value : String) -> Unit
) {

    Box(
        modifier = Modifier
            .wrapContentSize()
            .clickable(enabled = false, onClick = {}),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .padding(vertical = 100.dp)
                .fillMaxWidth(.8F)
                .wrapContentHeight()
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
                        text = pickerTitle,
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
                        .wrapContentHeight()
                ) {
                    LazyColumn(modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                    ) {
                        items(pickerItemList.size){ index ->
                            Spacer(modifier = Modifier.height(2.dp))
                            PickerItem(title = pickerItemList[index], isSelected = pickerItemList[index].equals(selectedPickerItem)) {
                                if (!selectedPickerItem.equals(pickerItemList[index])){
                                    onPickerItemSelected(pickerItemList[index])
                                }else{
                                    onPickerItemSelected("")
                                }
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                        }

                    }
                }
            }
        }
    }
}


@Composable
fun PickerItem(
    isSelected : Boolean,
    title : String,
    onItemClick : () -> Unit
) {
    Row(modifier = Modifier
        .padding(10.dp)
        .fillMaxWidth()
        .height(60.dp)
        .border(width = 1.dp, color = if (isSelected) TextColorPrimary else Color.Gray, shape = RoundedCornerShape(18))
        .background(color = if (isSelected) FilterDialogColor else Color.White, shape = RoundedCornerShape(18))
        .clip(RoundedCornerShape(18))
        .clickable{onItemClick()},
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = title, style = TextStyle(color = Color.Black, fontSize = 13.sp, fontWeight = W500), textAlign = TextAlign.Start)
        Spacer(modifier = Modifier.fillMaxWidth(.8F))
        RadioButton(onClick = {onItemClick()}, selected = isSelected, colors = RadioButtonDefaults.colors(selectedColor = ButtonColorPrimary, unselectedColor = Color.Gray))
    }
}