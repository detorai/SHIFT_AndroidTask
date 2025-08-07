package com.example.shift_androidtask.ui.feature.about.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.shift_androidtask.data.common.loadImage
import com.example.shift_androidtask.domain.entities.UserPicture

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutTopBar(
    top: Int,
    picture: String?,
    onClick: ()-> Unit
){
    TopAppBar(
        title = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ){
                Image(
                    bitmap = loadImage(picture),
                    contentDescription = "UserImage",
                    modifier = Modifier.wrapContentSize()
                )
                IconButton(
                    onClick = {
                        onClick()
                    },
                    modifier = Modifier.align(Alignment.CenterStart).size(40.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = Color.White,
                        containerColor = Color.Black
                    ),
                ) {
                    Icon(
                        Icons.Default.KeyboardArrowLeft,
                        contentDescription = "ButtonBack",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        },
        modifier = Modifier.padding(top = top.dp),
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        )
    )
}