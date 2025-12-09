package com.example.tictactoealma.data

import com.example.tictactoealma.R

object OpponentRepository {

    fun getOpponents(): List<Opponent> = listOf(
        Opponent(1, "noah", R.drawable.avatar01, 12),
        Opponent(2, "lea", R.drawable.avatar02, 1),
        Opponent(3, "jules", R.drawable.avatar03, 2),
        Opponent(4, "trump_beast", R.drawable.avatar04, 5),
        Opponent(5, "poutine", R.drawable.avatar05, 1)
    )
}
