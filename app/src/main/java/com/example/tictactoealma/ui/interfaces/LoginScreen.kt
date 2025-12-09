package com.example.tictactoealma.ui.interfaces

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoealma.R
import com.example.tictactoealma.data.Player
import com.example.tictactoealma.domain.Avatar
import com.example.tictactoealma.ui.component.AvatarItem

@Composable
fun LoginScreen(
    onPlayClick: (player: Player.PlayerX) -> Unit
) {
    val avatars = listOf(
        Avatar(1, R.drawable.avatar01),
        Avatar(2, R.drawable.avatar02),
        Avatar(3, R.drawable.avatar03),
        Avatar(4, R.drawable.avatar04),
        Avatar(5, R.drawable.avatar05),
        Avatar(6, R.drawable.avatar06),
        Avatar(7, R.drawable.avatar07),
        Avatar(8, R.drawable.avatar08),
        Avatar(9, R.drawable.avatar09),
        Avatar(10, R.drawable.avatar10),
        Avatar(11, R.drawable.avatar11),
        Avatar(12, R.drawable.avatar12),
        Avatar(13, R.drawable.avatar13),
        Avatar(14, R.drawable.avatar14),
        Avatar(15, R.drawable.avatar15),
        Avatar(16, R.drawable.avatar16),
        Avatar(17, R.drawable.avatar17),
        Avatar(18, R.drawable.avatar18),
        Avatar(19, R.drawable.avatar19),
        Avatar(20, R.drawable.avatar20),
        Avatar(21, R.drawable.avatar21),
        Avatar(22, R.drawable.avatar22),
        Avatar(23, R.drawable.avatar23),
        Avatar(24, R.drawable.avatar24),
        Avatar(25, R.drawable.avatar25)
    )

    var playerName by remember { mutableStateOf("") }
    var selectedAvatar by remember { mutableStateOf<Avatar?>(null) }

    val isFormValid = playerName.length > 5 && selectedAvatar != null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        //Image
        Image(
            painter = painterResource(id = R.drawable.tictactoe_alma),
            contentDescription = "Logo",
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .rotate(-30f)
        )

        Spacer(Modifier.height(30.dp))


        // ✅ Champ nom
        OutlinedTextField(
            value = playerName,
            onValueChange = { playerName = it },
            label = { Text(stringResource(R.string.player_name)) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = null
                )
            },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .border(
                    width = 2.dp,
                    color = Color.Blue,
                    shape = RoundedCornerShape(15.dp)
                )
        )


        Spacer(Modifier.height(30.dp))

        Row {
            Text(
                stringResource(R.string.choose_avatar),
                style = MaterialTheme.typography.titleMedium
            )
            Image(
                painter = painterResource(id = R.drawable.ic_x),
                contentDescription = null,
                modifier = Modifier.height(25.dp))
        }


        Spacer(Modifier.height(10.dp))

        // ✅ Carousel d’avatars
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(avatars) { avatar ->
                AvatarItem(
                    avatar = avatar,
                    isSelected = avatar == selectedAvatar,
                    onClick = { selectedAvatar = avatar }
                )
            }
        }

        Spacer(Modifier.height(40.dp))

        // ✅ Bouton Play
        Button(
            onClick = {
                selectedAvatar?.let {
                    onPlayClick(Player.PlayerX(playerName, it.imageRes))
                }
            },
            enabled = isFormValid,
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text(stringResource(id = R.string.play))
        }
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Login - Dark"
)
@Composable
fun LoginScreenPreviewDark() {
    MaterialTheme {
        LoginScreen(
            onPlayClick = {}
        )
    }
}


