package com.example.tictactoealma.domain

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import com.example.tictactoealma.data.Cell
import com.example.tictactoealma.data.EnumPlayer
import com.example.tictactoealma.data.MiniGameType

class TicTacToeController {

    private val _cells = mutableStateListOf<Cell>()
    val cells: SnapshotStateList<Cell> get() = _cells

    var currentPlayer by mutableStateOf(EnumPlayer.X)
        private set

    var winner by mutableStateOf<EnumPlayer?>(null)
        private set

    fun resetGame() {
        _cells.clear()

        for (i in 0..8) {
            val miniGame =
                if (i == 4) MiniGameType.SIMON
                else MiniGameType.QUIZ

            _cells.add(
                Cell(
                    index = i,
                    value = null,
                    miniGame = miniGame
                )
            )
        }

        currentPlayer = EnumPlayer.X
        winner = null
    }

    fun onCellSelected(index: Int): MiniGameType? {
        val cell = _cells[index]

        // Case déjà jouée ou partie finie
        if (cell.value != null || winner != null) return null

        return cell.miniGame
    }

    fun onMiniGameResult(state: GameState, index: Int, success: Boolean): GameState {
        if (!success || state.winner != null) return state

        val newCells = state.cells.toMutableList()
        newCells[index] = newCells[index].copy(value = state.currentPlayer)

        val newWinner = checkWinner(newCells)

        val nextPlayer =
            if (state.currentPlayer == EnumPlayer.X) EnumPlayer.O else EnumPlayer.X

        return state.copy(
            cells = newCells,
            winner = newWinner,
            currentPlayer = if (newWinner == null) nextPlayer else state.currentPlayer
        )
    }


    private fun switchPlayer() {
        currentPlayer =
            if (currentPlayer == EnumPlayer.X) EnumPlayer.O
            else EnumPlayer.X
    }

    private fun checkWinner(cells: List<Cell>): EnumPlayer? {
        val winningCombos = listOf(
            listOf(0, 1, 2),
            listOf(3, 4, 5),
            listOf(6, 7, 8),
            listOf(0, 3, 6),
            listOf(1, 4, 7),
            listOf(2, 5, 8),
            listOf(0, 4, 8),
            listOf(2, 4, 6)
        )

        for (combo in winningCombos) {
            val values = combo.map { cells[it].value }

            if (values.all { it == EnumPlayer.X }) return EnumPlayer.X
            if (values.all { it == EnumPlayer.O }) return EnumPlayer.O
        }

        return null
    }

}
