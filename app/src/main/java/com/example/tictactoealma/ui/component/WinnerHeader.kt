package com.example.tictactoealma.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.tictactoealma.R
import com.example.tictactoealma.data.EnumPlayer
import com.example.tictactoealma.data.Player
import android.os.Build.VERSION.SDK_INT
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest

@Composable
fun WinnerHeader(
    winner: Player,
    symbol: EnumPlayer
) {
    val context = LocalContext.current

    // 🔥 ImageLoader spécial GIF
    val imageLoader = remember {
        ImageLoader.Builder(context)
            .components {
                if (SDK_INT >= 28) {
                    add(ImageDecoderDecoder.Factory())
                } else {
                    add(GifDecoder.Factory())
                }
            }
            .build()
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
        ) {
            // Avatar devant le GIF
            Image(
                painter = painterResource(winner.avatarRes),
                contentDescription = null,
                modifier = Modifier
                    .size(150.dp)
                    .clip(CircleShape)
                    .align(Alignment.BottomCenter)
                    .offset(y = (-12).dp)
            )

            // 🎉 GIF confetti animé
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(R.drawable.confetti_gif) // ton GIF
                    .build(),
                imageLoader = imageLoader,
                contentDescription = null,
                modifier = Modifier.width(200.dp)
                    .height(150.dp)
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.winner) + " : " + symbol.name,
            style = MaterialTheme.typography.titleLarge,
            color = Color.Red
        )
    }
}


@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun WinnerHeaderPreview() {
    // 1. Crée un joueur factice pour l'aperçu
    val sampleWinner = Player.PlayerX(
        name = "Gagnant",
        // Remplacez ceci par une vraie ressource d'image de votre projet
        avatarRes = R.drawable.avatar01
    )

    // 2. Appelle votre composant avec les données factices
    WinnerHeader(
        winner = sampleWinner,
        symbol = EnumPlayer.X // Affiche le symbole 'X' comme gagnant
    )
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun WinnerHeaderPreviewPlayerO() {
    // 1. Crée un autre joueur factice
    val sampleWinnerO = Player.PlayerO(
        name = "Autre Gagnant",
        // Remplacez ceci par une vraie ressource d'image de votre projet
        avatarRes = R.drawable.avatar02
    )

    // 2. Appelle votre composant avec le symbole 'O'
    WinnerHeader(
        winner = sampleWinnerO,
        symbol = EnumPlayer.O // Affiche le symbole 'O' comme gagnant
    )
}