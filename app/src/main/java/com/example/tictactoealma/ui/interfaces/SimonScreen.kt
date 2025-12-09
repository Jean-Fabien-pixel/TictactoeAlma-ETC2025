package com.example.tictactoealma.ui.interfaces

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tictactoealma.domain.SimonController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SimonScreen(
    onResult: (Boolean) -> Unit
) {
    val controller = remember { SimonController() }
    val scope = rememberCoroutineScope()

    val colors = listOf(Color.Green, Color.Red, Color.Yellow, Color.Blue)

    var currentFlashIndex by remember { mutableStateOf<Int?>(null) }
    var isPlaying by remember { mutableStateOf(false) }
    var isPlayerTurn by remember { mutableStateOf(false) }   // <-- FIX IMPORTANT

    suspend fun playSequence() {
        controller.startShowSequence()
        isPlayerTurn = false     // <-- UI update

        val sequence = controller.getSequence()

        delay(300)
        for (index in sequence) {
            currentFlashIndex = index
            delay(400)
            currentFlashIndex = null
            delay(200)
        }

        controller.endShowSequence()
        isPlayerTurn = true       // <-- UI update
    }

    suspend fun startGame() {
        isPlaying = true
        controller.resetGame()
        controller.generateSequence()
        playSequence()
    }

    suspend fun nextLevel() {
        delay(600)
        controller.generateSequence()
        playSequence()
    }

    suspend fun handlePlayerInput(index: Int) {
        if (!isPlayerTurn) return   // sécurités

        val result = controller.playerInput(index)

        when (result) {
            null -> {} // continue
            true -> {
                isPlayerTurn = false
                if (controller.level > 3) {
                    onResult(true)
                } else {
                    nextLevel()
                }
            }
            false -> {
                isPlayerTurn = false
                onResult(false)
            }
        }
    }

    // UI --------------------------------------------------------

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFB3E5FC)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(Modifier.height(40.dp))
        Text("Simon Game", fontSize = 32.sp)
        Spacer(Modifier.height(40.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Row {
                SimonButton(colors[0], currentFlashIndex == 0, isPlayerTurn) {
                    scope.launch { handlePlayerInput(0) }
                }
                Spacer(Modifier.width(20.dp))
                SimonButton(colors[1], currentFlashIndex == 1, isPlayerTurn) {
                    scope.launch { handlePlayerInput(1) }
                }
            }

            Spacer(Modifier.height(20.dp))

            Row {
                SimonButton(colors[2], currentFlashIndex == 2, isPlayerTurn) {
                    scope.launch { handlePlayerInput(2) }
                }
                Spacer(Modifier.width(20.dp))
                SimonButton(colors[3], currentFlashIndex == 3, isPlayerTurn) {
                    scope.launch { handlePlayerInput(3) }
                }
            }
        }

        Spacer(Modifier.height(50.dp))

        Button(onClick = {
            scope.launch {
                if (!isPlaying) startGame()
                else playSequence()
            }
        }) {
            Text("Play")
        }
    }
}



@Composable
fun SimonButton(
    color: Color,
    isFlashing: Boolean,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val finalColor =
        if (isFlashing) color.copy(alpha = 0.4f)
        else color

    Box(
        modifier = Modifier
            .size(120.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(finalColor)
            .clickable(enabled = enabled) { onClick() }
    )
}

// ... (le reste de votre code)
@Preview(showBackground = true, name = "Simon Game Screen")
@Composable
fun SimonScreenPreview() {
    SimonScreen(
        onResult = { /* L'action de résultat ne fait rien dans l'aperçu */ }
    )
}