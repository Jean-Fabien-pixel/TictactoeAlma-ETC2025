package com.example.tictactoealma.domain

import androidx.compose.runtime.saveable.Saver
import com.example.tictactoealma.domain.GameState
import com.example.tictactoealma.data.Cell
import com.example.tictactoealma.data.EnumPlayer
import com.example.tictactoealma.data.MiniGameType
import com.example.tictactoealma.data.Player

/**
 * Saver permettant de sauvegarder et restaurer complètement l'état du jeu
 * (joueurs, grille, tour actuel, gagnant).
 *
 * Compatible rememberSaveable ✅
 */
val GameStateSaver: Saver<GameState, Any> = Saver(

    // 🔸 Sauvegarde
    save = { state ->
        listOf(
            // Player X
            state.playerX?.let { listOf(it.name, it.avatarRes) },

            // Player O
            state.playerO?.let { listOf(it.name, it.avatarRes) },

            // Grille
            state.cells.map { cell ->
                listOf(
                    cell.index,
                    cell.value?.name,
                    cell.miniGame.name
                )
            },

            // Joueur courant
            state.currentPlayer.name,

            // Gagnant
            state.winner?.name
        )
    },

    // 🔹 Restauration
    restore = { saved ->
        val data = saved as List<*>

        val playerX = (data[0] as List<*>?)?.let {
            Player.PlayerX(
                name = it[0] as String,
                avatarRes = it[1] as Int
            )
        }

        val playerO = (data[1] as List<*>?)?.let {
            Player.PlayerO(
                name = it[0] as String,
                avatarRes = it[1] as Int
            )
        }

        val cells = (data[2] as List<List<*>>).map {
            Cell(
                index = it[0] as Int,
                value = (it[1] as String?)?.let(EnumPlayer::valueOf),
                miniGame = MiniGameType.valueOf(it[2] as String)
            )
        }

        GameState(
            playerX = playerX,
            playerO = playerO,
            cells = cells,
            currentPlayer = EnumPlayer.valueOf(data[3] as String),
            winner = (data[4] as String?)?.let(EnumPlayer::valueOf)
        )
    }
)
