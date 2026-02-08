package com.farazsheikh.tummoclite.presentation.screen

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.W400
import androidx.compose.ui.text.font.FontWeight.Companion.W700
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.farazsheikh.tummoclite.presentation.component.CustomRadioPickerComponent
import com.farazsheikh.tummoclite.ui.theme.ButtonColorPrimary
import com.farazsheikh.tummoclite.ui.theme.TextColor1

@Composable
fun VehicleAddScreen(
    onArrowClickEvent : () -> Unit,
    onBrandEvent : () -> Unit,
    onModelEvent : () -> Unit,
    onFuelTypeEvent : () -> Unit,
    brandList : List<String>,
    vehicleModelList : List<String>,
    fuelTypeList : List<String>,
    brandDialogState : Boolean,
    modelDialogState : Boolean,
    fuelTypeDialogState : Boolean,
    inValidField : Boolean,
    selectedBrand : String,
    onSelectedBrandEvent : (value : String) -> Unit,
    selectedModel : String,
    onSelectedModelEvent : (value : String) -> Unit,
    selectedFuelType : String,
    onSelectedFuelTypeEvent : (value : String) -> Unit,
    vehicleNumberValue : String,
    onVehicleNumberEvent : (value : String) -> Unit,
    yearOfPurschaseValue : String,
    onYearOfPurchaseEvent : (value : String) -> Unit,
    ownerNameValue : String,
    onOwnerNameEvent : (value : String) -> Unit,
    onAddVehicleEvent : () -> Unit,
    onCloseEvent : () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Box(
            modifier = Modifier.fillMaxSize().alpha(if (brandDialogState || modelDialogState || fuelTypeDialogState) .4F else 1F),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(40.dp))
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 0.dp)) {
                    Icon(modifier = Modifier.size(18.dp).clickable{
                        onArrowClickEvent()
                    }, imageVector = Icons.Default.ArrowBack, contentDescription = "Back Arrow", tint = Color.Black)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(text = "Add Vehicle", style = TextStyle(color = Color.Black, fontSize = 16.sp, fontWeight = W700))
                }
                Spacer(modifier = Modifier.height(10.dp))
                LazyColumn (
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(.72F)
                ) {
                    item{
                        Spacer(modifier = Modifier.height(32.dp))
                        Column(modifier = Modifier.fillMaxWidth().wrapContentHeight()) {
                            Text("VEHICLE DETAILS",style = TextStyle(color = TextColor1, fontSize = 12.sp, fontWeight = W700, letterSpacing = 1.sp))
                            Spacer(modifier = Modifier.height(14.dp))
                            OutlinedTextField(modifier = Modifier.fillMaxWidth().clickable{
                                onBrandEvent()
                            }, enabled = false,value = if (selectedBrand.isEmpty()) "Select a brand" else selectedBrand, onValueChange = {}, label = {
                                Text("Brand", style = TextStyle(fontSize = 14.sp, color = Color.LightGray))
                            }, textStyle = TextStyle(color = Color.Gray, fontSize = 16.sp, fontWeight = W400), trailingIcon = {
                                Icon(imageVector = Icons.Default.KeyboardArrowDown, contentDescription = "Arrow Down")
                            })
                            Spacer(modifier = Modifier.height(32.dp))
                            OutlinedTextField(modifier = Modifier.fillMaxWidth().clickable{
                                onModelEvent()
                            }, enabled = false,value = if (selectedModel.isEmpty()) "Select a model" else selectedModel, onValueChange = {}, label = {
                                Text("Model", style = TextStyle(fontSize = 14.sp, color = Color.LightGray))
                            }, textStyle = TextStyle(color = Color.Gray, fontSize = 16.sp, fontWeight = W400),  trailingIcon = {
                                Icon(imageVector = Icons.Default.KeyboardArrowDown, contentDescription = "Arrow Down")
                            })
                            Spacer(modifier = Modifier.height(32.dp))
                            OutlinedTextField(modifier = Modifier.fillMaxWidth().clickable{
                                onFuelTypeEvent()
                            }, enabled = false,value = if (selectedFuelType.isEmpty()) "Select fuel type" else selectedFuelType, onValueChange = {}, label = {
                                Text("Fuel Type", style = TextStyle(fontSize = 14.sp, color = Color.LightGray))
                            }, textStyle = TextStyle(color = Color.Gray, fontSize = 16.sp, fontWeight = W400),  trailingIcon = {
                                Icon(imageVector = Icons.Default.KeyboardArrowDown, contentDescription = "Arrow Down")
                            })
                            Spacer(modifier = Modifier.height(32.dp))
                            OutlinedTextField(modifier = Modifier.fillMaxWidth().clickable{
                                onBrandEvent()
                            }, enabled = true,value = vehicleNumberValue, onValueChange = { onVehicleNumberEvent(it)}, label = {
                                Text("Vehicle Number", style = TextStyle(fontSize = 14.sp, color = Color.LightGray))
                            }, placeholder = {
                                Text("Enter vehicle number (e.g., MH 12 AB 1234)", style = TextStyle(fontSize = 14.sp, color = Color.LightGray))
                            }, textStyle = TextStyle(color = Color.Gray, fontSize = 16.sp, fontWeight = W400))
                        }
                    }
                    item {
                        Spacer(modifier = Modifier.height(42.dp))
                        Column(modifier = Modifier.fillMaxWidth().wrapContentHeight()) {
                            Text("OTHER DETAILS",style = TextStyle(color = TextColor1, fontSize = 12.sp, fontWeight = W700, letterSpacing = 1.sp))
                            Spacer(modifier = Modifier.height(14.dp))
                            OutlinedTextField(modifier = Modifier.fillMaxWidth().clickable{
                                onBrandEvent()
                            }, enabled = true,value = yearOfPurschaseValue, onValueChange = { onYearOfPurchaseEvent(it)}, label = {
                                Text("Year Of Purchase", style = TextStyle(fontSize = 14.sp, color = Color.LightGray))
                            }, placeholder = {
                                Text("Enter Year Of Purchase", style = TextStyle(fontSize = 14.sp, color = Color.LightGray))
                            }, textStyle = TextStyle(color = Color.Gray, fontSize = 16.sp, fontWeight = W400))
                            Spacer(modifier = Modifier.height(32.dp))
                            OutlinedTextField(modifier = Modifier.fillMaxWidth().clickable{
                                onBrandEvent()
                            }, enabled = true,value = ownerNameValue, onValueChange = { onOwnerNameEvent(it)}, label = {
                                Text("Owner Name", style = TextStyle(fontSize = 14.sp, color = Color.LightGray))
                            }, placeholder = {
                                Text("Enter owner's full name", style = TextStyle(fontSize = 14.sp, color = Color.LightGray))
                            }, textStyle = TextStyle(color = Color.Gray, fontSize = 16.sp, fontWeight = W400))
                        }
                    }
                }
            }

            Box(modifier = Modifier.fillMaxSize().padding(bottom = 60.dp), contentAlignment = Alignment.BottomCenter) {
                Button(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp), onClick = {onAddVehicleEvent()}, colors = ButtonDefaults.buttonColors(containerColor = ButtonColorPrimary)) {
                    Text("Add Vehicle", style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.W700, color = Color.White), textAlign = TextAlign.Center)
                }
            }

        }

        if (brandDialogState){
            CustomRadioPickerComponent(
                pickerTitle = "Select Vehicle Brand",
                pickerItemList = brandList,
                selectedPickerItem = selectedBrand,
                onCloseEvent = { onCloseEvent() }
            ) {
                onSelectedBrandEvent(it)
            }
        }

        if (modelDialogState){
            CustomRadioPickerComponent(
                pickerTitle = "Select Vehicle Model",
                pickerItemList = vehicleModelList,
                selectedPickerItem = selectedModel,
                onCloseEvent = { onCloseEvent() }
            ) {
                onSelectedModelEvent(it)
            }
        }

        if (fuelTypeDialogState){
            CustomRadioPickerComponent(
                pickerTitle = "Select Fuel Model",
                pickerItemList = fuelTypeList,
                selectedPickerItem = selectedFuelType,
                onCloseEvent = { onCloseEvent() }
            ) {
                onSelectedFuelTypeEvent(it)
            }
        }

        if (inValidField){
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.BottomCenter
            ) {
                Row(
                    modifier = Modifier.padding(bottom = 140.dp).fillMaxWidth(.9F).height(30.dp).background(color = Color.White, shape = RoundedCornerShape(50)).border(1.dp,Color.Red,
                        RoundedCornerShape(50)),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Input field's are empty : Invalid Field", textAlign = TextAlign.Center, color = Color.Red)
                }
            }
        }

    }

}