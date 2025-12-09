package com.example.tictactoealma.data

data class Cell(
    val index: Int,
    val value: EnumPlayer? = null,
    val miniGame: MiniGameType
)

