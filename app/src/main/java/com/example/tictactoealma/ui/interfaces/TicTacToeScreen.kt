package com.example.tictactoealma.ui.interfaces

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tictactoealma.R
import com.example.tictactoealma.data.EnumPlayer
import com.example.tictactoealma.data.Player
import com.example.tictactoealma.data.QuizItem
import com.example.tictactoealma.data.QuizRepository
import com.example.tictactoealma.domain.GameState
import com.example.tictactoealma.domain.GameStateSaver
import com.example.tictactoealma.domain.TicTacToeController
import com.example.tictactoealma.ui.component.TicTacToeGrid
import com.example.tictactoealma.ui.component.TurnHeader
import com.example.tictactoealma.ui.component.WinnerHeader

@Composable
fun TicTacToeScreen(
    playerX: Player.PlayerX,
    playerO: Player.PlayerO,
    navController: NavController,
    onRestart: () -> Unit,
    onEndGame: () -> Unit
) {
    val context = LocalContext.current
    val quizRepo = remember { QuizRepository(context) }
    val controller = remember { TicTacToeController() }

    var showMiniGame by remember { mutableStateOf(false) }
    var selectedCellIndex by rememberSaveable { mutableStateOf(-1) }
    var quizAnswer by remember { mutableStateOf("") }
    var currentQuiz by remember { mutableStateOf<QuizItem?>(null) }

    // ⚠️ GameState AVANT l'effet aussi
    var gameState by rememberSaveable(
        stateSaver = GameStateSaver
    ) {
        mutableStateOf(
            GameState(
                playerX = playerX,
                playerO = playerO
            )
        )
    }

    // --- Récupération du résultat du Simon ---
    val savedStateHandle = navController.currentBackStackEntry?.savedStateHandle
    val simonResult = savedStateHandle
        ?.getLiveData<Boolean>("simon_result")
        ?.observeAsState()

    LaunchedEffect(simonResult?.value) {
        if (simonResult?.value == true) {
            gameState = controller.onMiniGameResult(
                state = gameState,
                index = selectedCellIndex,
                success = true
            )
            savedStateHandle?.set("simon_result", null)
        }
    }

    // ---- UI ----

    val cells = gameState.cells.map { cell ->
        when (cell.value) {
            EnumPlayer.X -> R.drawable.ic_x
            EnumPlayer.O -> R.drawable.ic_o
            null -> null
        }
    }

    val currentPlayer =
        if (gameState.currentPlayer == EnumPlayer.X) playerX else playerO


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(Modifier.height(24.dp))

        if (gameState.winner != null) {
            WinnerHeader(
                winner = if (gameState.winner == EnumPlayer.X) playerX else playerO,
                symbol = gameState.winner!!
            )
        } else {
            TurnHeader(player = currentPlayer)
        }

        Spacer(Modifier.height(24.dp))

        // --- GRILLE ---
        TicTacToeGrid(
            cells = cells,
            enabled = gameState.winner == null,
            onCellClick = { index ->

                selectedCellIndex = index

                if (index == 4) {
                    navController.navigate("simon_game")
                } else {
                    currentQuiz = quizRepo.getRandomQuestion()
                    showMiniGame = true
                }
            }
        )

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = {
                gameState = GameState(
                    playerX = playerX,
                    playerO = playerO
                )
                onRestart()
            },
            modifier = Modifier.width(200.dp)
        ) {
            Text(stringResource(R.string.restart_game))
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = onEndGame,
            modifier = Modifier.width(200.dp)
        ) {
            Text(stringResource(R.string.end_game))
        }
    }


    // ---- MINI-JEU QUIZ ----
    if (showMiniGame && currentQuiz != null) {
        AlertDialog(
            onDismissRequest = {
                showMiniGame = false
                quizAnswer = ""
            },
            title = { Text("Mini-jeu : Quiz") },
            text = {
                Column {
                    Text(currentQuiz!!.question)
                    Spacer(Modifier.height(8.dp))
                    TextField(
                        value = quizAnswer,
                        onValueChange = { quizAnswer = it },
                        label = { Text("Votre réponse") }
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    val success = quizAnswer.trim().lowercase() == currentQuiz!!.answer
                    if (success) {
                        gameState = controller.onMiniGameResult(
                            state = gameState,
                            index = selectedCellIndex,
                            success = true
                        )
                    }
                    showMiniGame = false
                    quizAnswer = ""
                }) {
                    Text(text = stringResource( id = R.string.validate))
                }
            },
            dismissButton = {
                Button(onClick = {
                    showMiniGame = false
                    quizAnswer = ""
                }) {
                    Text(text = stringResource( id = R.string.cancel))
                }
            }
        )
    }
}


@Preview(showSystemUi = true)
@Composable
fun TicTacToeScreenPreview() {
    val x = Player.PlayerX("Joueur X", R.drawable.avatar05)
    val o = Player.PlayerO("Joueur O", R.drawable.avatar02)

    // ✔ Le seul NavController autorisé
    val navController = rememberNavController()

    TicTacToeScreen(
        playerX = x,
        playerO = o,
        navController = navController,
        onRestart = {},
        onEndGame = {}
    )
}
