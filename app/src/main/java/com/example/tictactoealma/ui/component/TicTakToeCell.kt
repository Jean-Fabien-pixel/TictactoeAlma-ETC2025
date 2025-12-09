package com.example.tictactoealma.ui.component

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun TicTacToeCell(
    imageRes: Int?,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(120.dp)
            .aspectRatio(1f)
            .clickable(
                enabled = enabled,
                onClick = onClick
            ).background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        imageRes?.let {
            Icon(
                painter = painterResource(it),
                contentDescription = null,
                tint = Color.Unspecified
            )
        }
    }
}

