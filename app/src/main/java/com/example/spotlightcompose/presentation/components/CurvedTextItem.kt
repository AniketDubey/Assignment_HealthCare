package com.example.spotlightcompose.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.spotlightcompose.R

@Composable
fun CurvedTextItem() {
    CurvedText(
        text = stringResource(R.string.curve_text),
        radius = 220f,
        compressionFactor = 2.1f,
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
    )
}
