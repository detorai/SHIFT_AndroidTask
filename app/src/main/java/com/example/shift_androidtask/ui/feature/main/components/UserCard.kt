package com.example.shift_androidtask.ui.feature.main.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.shift_androidtask.data.common.loadImage
import com.example.shift_androidtask.domain.entities.User

@Composable
fun UserCard(
    user: User,
    onClick: ()-> Unit
){
    Row (
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.White, RoundedCornerShape(10.dp))
            .border(1.dp, shape = RoundedCornerShape(10.dp), color = Color.Black)
            .clickable {
                onClick()
            }
            .padding(10.dp)
    ) {
        Image(
            bitmap = loadImage(user.picture),
            contentDescription = "UserImage",
            modifier = Modifier.wrapContentSize()
        )
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 10.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.End
            ) {
            Text(
                "${user.nameTitle} ${user.firstName} ${user.lastName}",
            )
            Text("${user.country}, ${user.state}\n${user.city}, ${user.streetName}, ${user.streetNumber}",
                textAlign = TextAlign.End)
            Text("${user.phone}")
        }
    }
}