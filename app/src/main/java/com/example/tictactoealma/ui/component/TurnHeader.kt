package com.example.tictactoealma.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoealma.R
import com.example.tictactoealma.data.Player

@Composable
fun TurnHeader(player: Player) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Box() {
            Image(
                painter = painterResource(player.avatarRes),
                contentDescription = null,
                modifier = Modifier
                    .size(200.dp)
            )

            Image(
                painter = painterResource(player.symbolRes),
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp)
                    .align(alignment = Alignment.TopEnd)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(id = R.string.players_turn,
                player.name.take(6))
        )
    }
}


@Preview(showBackground = true)
@Composable
fun TurnHeaderPreview() {
    TurnHeader(
        player = Player.PlayerX("John Doe", R.drawable.avatar01)
    )
}

@Preview(showBackground = true)
@Composable
fun TurnHeaderPreviewLongName() {
    TurnHeader(
        player = Player.PlayerO("Très long nom de joueur", R.drawable.avatar01)
    )
}