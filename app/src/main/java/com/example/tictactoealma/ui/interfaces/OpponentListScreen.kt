package com.example.tictactoealma.ui.interfaces

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoealma.R
import com.example.tictactoealma.data.Opponent
import com.example.tictactoealma.data.OpponentRepository
import com.example.tictactoealma.ui.component.OpponentItem
import com.example.tictactoealma.ui.component.PlayerHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OpponentListScreen(
    playerName: String,
    playerAvatarRes: Int,
    onOpponentSelected: (Opponent) -> Unit,
    onBack: () -> Unit
) {
    val opponents = remember { OpponentRepository.getOpponents() }

    Scaffold(
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Header joueur X
            PlayerHeader(
                playerName = playerName,
                playerAvatarRes = playerAvatarRes,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(stringResource(id = R.string.title_opponent_list))

                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    painter = painterResource(id = R.drawable.ic_o),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)

                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ✅ Liste cliquable des adversaires
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                items(opponents) { opponent ->
                    OpponentItem(
                        opponent = opponent,
                        onClick = {
                            // Navigation vers TicTacToe
                            onOpponentSelected(opponent)
                        }
                    )
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun OpponentListScreenPreview() {
    MaterialTheme {
        OpponentListScreen(
            playerName = "Yoctan",
            playerAvatarRes = R.drawable.avatar05,
            onOpponentSelected = {},
            onBack = {}
        )
    }
}

