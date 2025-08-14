package com.example.musicplus.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.musicplus.R
import com.example.musicplus.components.NavigateButton
import com.example.musicplus.ui.theme.MusicPlusTheme


@Composable
fun HomeScreen(
    onDjClick: () -> Unit,
    onProductionClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center ,
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = stringResource(R.string.app_name),
            modifier = Modifier.size(250.dp)
        )
        Spacer(modifier = Modifier.size(100.dp))
        NavigateButton(
            title = stringResource(R.string.navigate_to_dj),
            onClick = onDjClick
        )
        NavigateButton(
            title = stringResource(R.string.navigate_to_production),
            onClick = onProductionClick
        )
    }
}



@Preview(showBackground = true)
@Composable
fun PreviewFunction() {
    MusicPlusTheme {
       HomeScreen(
           onDjClick = {},
           onProductionClick = {}
       )
    }
}