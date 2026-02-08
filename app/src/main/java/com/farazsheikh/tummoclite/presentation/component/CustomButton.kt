package com.farazsheikh.tummoclite.presentation.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CustomButton(
    layoutWeight : Float = 1F,
    buttonTextValue : String,
    isFilled : Boolean,
    color : Color,
    onButtonClickEvent : () -> Unit
) {
    Button(
        modifier = Modifier
            .padding(horizontal = 6.dp)
            .height(44.dp)
            .fillMaxWidth(layoutWeight)
        ,
        shape = ButtonDefaults.outlinedShape,
        border = BorderStroke(width = if (!isFilled) 1.dp else 0.dp, color = Color.LightGray),
        colors = ButtonDefaults.buttonColors(containerColor = color),
        onClick = {onButtonClickEvent()}
    ) {
        Text(text = buttonTextValue, style = TextStyle(fontSize = 16.sp, color = if (isFilled) Color.White else Color.Black))
    }
}