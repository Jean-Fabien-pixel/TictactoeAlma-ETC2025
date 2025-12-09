package com.example.tictactoealma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tictactoealma.data.Player
import com.example.tictactoealma.domain.GameState
import com.example.tictactoealma.domain.GameStateSaver
import com.example.tictactoealma.ui.interfaces.LoginScreen
import com.example.tictactoealma.ui.interfaces.OpponentListScreen
import com.example.tictactoealma.ui.interfaces.SimonScreen
import com.example.tictactoealma.ui.interfaces.TicTacToeScreen
import com.example.tictactoealma.ui.theme.TicTacToeAlmaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TicTacToeAlmaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavHost(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun AppNavHost(modifier: Modifier) {
    val navController = rememberNavController()
    var gameState by rememberSaveable(
        stateSaver = GameStateSaver
    ) {
        mutableStateOf(GameState())
    }

    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {

        composable("login") {
            LoginScreen(
                onPlayClick = { player ->
                    gameState.playerX = player
                    navController.navigate("opponent_selection")
                }
            )
        }

        composable("opponent_selection") {
            val playerX = gameState.playerX!!

            OpponentListScreen(
                playerName = playerX.name,
                playerAvatarRes = playerX.avatarRes,
                onOpponentSelected = { opponent ->

                    // ✅ Conversion PROPRE ici
                    gameState.playerO = Player.PlayerO(
                        name = opponent.oppsName,
                        avatarRes = opponent.avatarRes
                    )

                    navController.navigate("tictactoe")
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("tictactoe") {
            val playerX = gameState.playerX!!
            val playerO = gameState.playerO!!

            TicTacToeScreen(
                playerX = playerX,
                playerO = playerO,
                navController = navController,
                onRestart = {
                    navController.popBackStack()
                },
                onEndGame = {
                    navController.navigate("login")
                })
        }

        composable("simon_game") {
            SimonScreen(
                onResult = { success ->
                    // On renvoie le résultat à TicTacToeScreen
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("simon_result", success)

                    // On revient au morpion
                    navController.popBackStack()
                }
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    TicTacToeAlmaTheme {
        LoginScreen(onPlayClick = {})
    }
}