package com.example.tictactoealma.data

import androidx.annotation.DrawableRes
import com.example.tictactoealma.R

sealed class Player(
    open val name: String,
    @DrawableRes open val avatarRes: Int,
    @DrawableRes open val symbolRes: Int,
    val victories: Int = 0
) {

    data class PlayerX(
        override val name: String,
        @DrawableRes override val avatarRes: Int
    ) : Player(
        name = name,
        avatarRes = avatarRes,
        symbolRes = R.drawable.ic_x
    )

    data class PlayerO(
        override val name: String,
        @DrawableRes override val avatarRes: Int
    ) : Player(
        name = name,
        avatarRes = avatarRes,
        symbolRes = R.drawable.ic_o
    )
}
