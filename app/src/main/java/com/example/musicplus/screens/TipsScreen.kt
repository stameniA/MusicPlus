package com.example.musicplus.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.musicplus.components.TipCard
import com.example.musicplus.data.Tip
import androidx.compose.ui.Modifier

@Composable
fun TipsScreen(
    list: List<Tip>,
    modifier: Modifier = Modifier
    ) {
    LazyColumn() {
        items(list) {item ->
            TipCard(item)
        }
    }
}