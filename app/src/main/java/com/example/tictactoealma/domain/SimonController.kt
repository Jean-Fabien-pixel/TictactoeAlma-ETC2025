package com.example.tictactoealma.domain

import kotlin.random.Random

class SimonController {

    private val sequence = mutableListOf<Int>()
    var level = 1
        private set

    private var playerIndex = 0

    var isShowingSequence = false
        private set

    var isPlayerTurn = false
        private set

    // 0 = Vert
    // 1 = Rouge
    // 2 = Jaune
    // 3 = Bleu
    fun generateSequence() {
        if (level == 1 && sequence.isEmpty()) {
            sequence.add(Random.nextInt(0, 4))
        } else {
            sequence.add(Random.nextInt(0, 4))
        }
        playerIndex = 0
    }

    fun getSequence(): List<Int> {
        return sequence
    }

    fun startShowSequence() {
        isShowingSequence = true
        isPlayerTurn = false
        playerIndex = 0
    }

    fun endShowSequence() {
        isShowingSequence = false
        isPlayerTurn = true
    }

    /**
     * @return null → continue
     *         true → séquence correcte -> level up
     *         false → erreur -> game over
     */
    fun playerInput(colorIndex: Int): Boolean? {
        if (!isPlayerTurn) return null

        return if (colorIndex == sequence[playerIndex]) {
            // bonne réponse
            playerIndex++

            if (playerIndex == sequence.size) {
                level++
                isPlayerTurn = false
                playerIndex = 0   // <-- FIX IMPORTANT !
                return true
            } else {
                null
            }

        } else {
            // Mauvaise réponse -> échec
            isPlayerTurn = false
            false
        }
    }

    fun resetGame() {
        sequence.clear()
        level = 1
        playerIndex = 0
        isShowingSequence = false
        isPlayerTurn = false
    }
}
