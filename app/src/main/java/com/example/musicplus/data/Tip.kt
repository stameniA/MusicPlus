package com.example.musicplus.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Tip(
    @StringRes val title: Int,
    @DrawableRes val image: Int,
    @StringRes val text: Int
)
