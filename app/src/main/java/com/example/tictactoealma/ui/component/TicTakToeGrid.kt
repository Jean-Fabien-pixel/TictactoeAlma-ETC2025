package com.example.tictactoealma.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoealma.R

@Composable
fun TicTacToeGrid(
    cells: List<Int?>,
    enabled: Boolean,
    onCellClick: (Int) -> Unit
) {
//    onCellClick = { index ->
//        selectedCellIndex = index
//        showMiniGame = true
//    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
    ) {
        itemsIndexed(cells) { index, imageRes ->
            TicTacToeCell(
                imageRes = imageRes,
                enabled = enabled && imageRes == null,
                onClick = { onCellClick(index) }
            )
        }
    }
}



// Preview pour une grille de morpion partiellement remplie
@Preview(showBackground = true)
@Composable
fun TicTacToeGridPreview() {
    // Crée une liste d'exemple pour l'état du jeu
    val sampleCells = listOf(
        R.drawable.ic_x, R.drawable.ic_o, R.drawable.ic_x,
        R.drawable.ic_o, null, R.drawable.ic_x,
        R.drawable.ic_o, null, null
    )
    TicTacToeGrid(
        cells = sampleCells,
        enabled = true,
        onCellClick = { /* Dans la preview, l'action de clic ne fait rien */ }
    )
}

// Preview pour une grille vide
@Preview(showBackground = true)
@Composable
fun EmptyTicTacToeGridPreview() {
    // Crée une liste avec 9 éléments nuls pour une grille vide
    val emptyCells = List(9) { null }
    TicTacToeGrid(
        cells = emptyCells,
        enabled = true,
        onCellClick = { }
    )
}