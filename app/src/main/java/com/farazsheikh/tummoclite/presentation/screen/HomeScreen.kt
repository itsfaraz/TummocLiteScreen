package com.farazsheikh.tummoclite.presentation.screen


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.farazsheikh.tummoclite.R
import com.farazsheikh.tummoclite.data.database.entity.UserInfo
import com.farazsheikh.tummoclite.data.database.entity.VehicleInfo
import com.farazsheikh.tummoclite.presentation.component.FilterComponent
import com.farazsheikh.tummoclite.ui.theme.ButtonColorPrimary
import com.farazsheikh.tummoclite.ui.theme.HomeChartPrimary
import com.farazsheikh.tummoclite.ui.theme.HomePrimary
import com.farazsheikh.tummoclite.ui.theme.HomePrimaryHalf
import com.farazsheikh.tummoclite.ui.theme.TextColorPrimary
import com.farazsheikh.tummoclite.ui.theme.TotalEVVehicleCard
import com.farazsheikh.tummoclite.ui.theme.TotalVehicleCard

@Composable
fun HomeScreen(
    userInfo: UserInfo,
    vehicleInfoList : List<VehicleInfo>,
    filterBrandList :  List<Pair<String, Boolean>>,
    filterFuelTypeList :  List<Pair<String, Boolean>>,
    onBrandFilterEvent : (brandFilter : String) -> Unit,
    onFuelTypeFilterEvent : (fuelTypeFilter : String) -> Unit,
    filterDialogState : Boolean,
    addVehicleEvent : () -> Unit,
    onFilterClickEvent : () -> Unit,
    onApplyEvent: () -> Unit,
    onClearEvent: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Box(
            modifier = Modifier.fillMaxSize().alpha(if (filterDialogState) .4F else 1F),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                        .background(color = HomePrimary)
                        .padding(horizontal = 10.dp, vertical = 20.dp)
                ) {
                    Spacer(modifier = Modifier.height(20.dp))
                    Row(modifier = Modifier.fillMaxWidth().wrapContentHeight()) {
                        Row(
                            modifier = Modifier.size(50.dp).background(color = Color.White, shape = RoundedCornerShape(100)),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(modifier = Modifier.size(30.dp), painter = painterResource(R.drawable.ic_avatar), contentDescription = "Avatar", contentScale = ContentScale.Inside)
                        }
                        Spacer(modifier = Modifier.width(20.dp))
                        Column(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(text = "Hi, ${userInfo.firstName} \uD83D\uDC4B", style = TextStyle(fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = Color.White))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = "Welcome Back!", style = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = Color.White))
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Row(
                        modifier = Modifier
                            .height(200.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth(.5F)
                                .padding(8.dp)
                                .background(color = TotalVehicleCard, shape = RoundedCornerShape(10))
                                .padding(5.dp)
                            ,
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.Start
                        ) {
                            Text(text = "\uD83D\uDE98", style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold))
                            Spacer(modifier = Modifier.height(20.dp))
                            Text(text = "2300", style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold))
                            Spacer(modifier = Modifier.height(18.dp))
                            Text(text = "Total Vehicles", style = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.W500))
                            Spacer(modifier = Modifier.height(2.dp))
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth(1F)
                                .padding(8.dp)
                                .background(color = TotalEVVehicleCard, shape = RoundedCornerShape(10))
                                .padding(5.dp)

                            ,
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.Start
                        ) {
                            Text(text = "⚡", style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold))
                            Spacer(modifier = Modifier.height(20.dp))
                            Text(text = "2300", style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold))
                            Spacer(modifier = Modifier.height(18.dp))
                            Text(text = "Total EV", style = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.W500))
                            Spacer(modifier = Modifier.height(2.dp))
                        }
                    }
                }

                Column(
                    modifier = Modifier.fillMaxSize()
                        .padding(12.dp)
                        .background(color = HomePrimaryHalf),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.Start
                ) {
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(text = "Vehicle Inventory List", style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.W700))
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(colors = ButtonDefaults.buttonColors(containerColor = Color.White), border = BorderStroke(width = .8.dp, color = Color.LightGray), onClick = {
                        onFilterClickEvent()
                    }) {
                        Row(
                            modifier = Modifier.height(30.dp).wrapContentWidth().padding(2.dp),
                            horizontalArrangement = Arrangement.Start,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(painter = painterResource(R.drawable.ic_filter_option), contentDescription = "Filter Options", tint = Color.Black)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(text = "Filter", color = Color.Black)
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.height(80.dp).background(color = HomeChartPrimary, shape = RoundedCornerShape(32,32,0,0)).fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            modifier = Modifier.fillMaxHeight().fillMaxWidth(.25F).border(width = 1.dp,color = Color.LightGray, shape = RoundedCornerShape(32,0,0,0)),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Model & Brand", textAlign = TextAlign.Center)
                        }

                        Row(
                            modifier = Modifier.fillMaxHeight().fillMaxWidth(.35F).border(width = 1.dp,color = Color.LightGray),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Vehicle Number", textAlign = TextAlign.Center)
                        }

                        Row(
                            modifier = Modifier.fillMaxHeight().fillMaxWidth(.50F).border(width = 1.dp,color = Color.LightGray),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Fuel Type", textAlign = TextAlign.Center)
                        }

                        Row(
                            modifier = Modifier.fillMaxHeight().fillMaxWidth().border(width = 1.dp,color = Color.LightGray, shape = RoundedCornerShape(0,32,0,0)),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Year of Purchase", textAlign = TextAlign.Center)
                        }
                    }
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Top
                    ) {
                        items(
                            count = vehicleInfoList.size
                        ){ index ->
                            vehicleInfoList[index]?.let { info ->
                                Row(
                                    modifier = Modifier.height(80.dp).background(color = Color.White).fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if(index == vehicleInfoList.size-1){

                                        Row(modifier = Modifier.fillMaxHeight().fillMaxWidth(.25F).border(width =1.dp,color = Color.LightGray, shape = RoundedCornerShape(0,0,0,32))) {
                                            Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                                Text(info.vBrand, style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W500))
                                                Text(info.vModel, style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Normal))
                                            }

                                        }
                                        Row(modifier = Modifier.fillMaxHeight().fillMaxWidth(.35F).border(width =1.dp,color = Color.LightGray), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                                            Text(info.vNumber, style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W700, color = TextColorPrimary))
                                        }
                                        Row(modifier = Modifier.fillMaxHeight().fillMaxWidth(.50F).border(width =1.dp,color = Color.LightGray), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                                            Text(info.vFuelType, style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W500))
                                        }
                                        Row(modifier = Modifier.fillMaxHeight().fillMaxWidth().border(width = 1.dp,color = Color.LightGray, shape = RoundedCornerShape(0,0,32,0)), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                                            info.otherDetails?.let {
                                                Text(it.yearOP.toString(), style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W500))
                                            }
                                        }

                                    }else{
                                        Row(modifier = Modifier.fillMaxHeight().fillMaxWidth(.25F).border(width =1.dp,color = Color.LightGray)) {
                                            Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                                Text(info.vBrand, style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W500))
                                                Text(info.vModel, style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Normal))
                                            }

                                        }
                                        Row(modifier = Modifier.fillMaxHeight().fillMaxWidth(.35F).border(width =1.dp,color = Color.LightGray), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                                            Text(info.vNumber, style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W700, color = TextColorPrimary))
                                        }
                                        Row(modifier = Modifier.fillMaxHeight().fillMaxWidth(.50F).border(width =1.dp,color = Color.LightGray), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                                            Text(info.vFuelType, style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W500))
                                        }
                                        Row(modifier = Modifier.fillMaxHeight().fillMaxWidth().border(width = 1.dp,color = Color.LightGray), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                                            info.otherDetails?.let {
                                                Text(it.yearOP.toString(), style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W500))
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Box(modifier = Modifier.fillMaxSize().padding(end = 20.dp), contentAlignment = Alignment.BottomEnd) {
                Button(modifier = Modifier.padding(bottom = 55.dp).width(180.dp).height(60.dp), onClick = { addVehicleEvent() }, colors = ButtonDefaults.buttonColors(containerColor = ButtonColorPrimary)) {
                    Text("+ Add Vehicle", style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.W700, color = Color.White), textAlign = TextAlign.Center)
                }
            }
        }

        if (filterDialogState){
            FilterComponent(
                brandList = filterBrandList,
                fuelTypeList = filterFuelTypeList,
                onCloseEvent = {onFilterClickEvent()},
                onBrandFilterEvent = {onBrandFilterEvent(it)},
                onFuelTypeFilterEvent = {onFuelTypeFilterEvent(it)},
                onApplyFilterEvent = {
                    onApplyEvent()
                },
                onClearEvent = {
                    onClearEvent()
                })
        }

    }


}