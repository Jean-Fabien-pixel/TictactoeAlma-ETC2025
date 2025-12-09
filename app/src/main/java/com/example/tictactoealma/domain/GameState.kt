package com.example.tictactoealma.domain

import com.example.tictactoealma.data.Cell
import com.example.tictactoealma.data.EnumPlayer
import com.example.tictactoealma.data.MiniGameType
import com.example.tictactoealma.data.Player

data class GameState(
    var playerX: Player.PlayerX? = null,
    var playerO: Player.PlayerO? = null,

    val cells: List<Cell> = List(9) {
        Cell(
            index = it,
            value = null,
            miniGame = if (it == 4) MiniGameType.SIMON else MiniGameType.QUIZ
        )
    },

    val currentPlayer: EnumPlayer = EnumPlayer.X,
    val winner: EnumPlayer? = null
)
