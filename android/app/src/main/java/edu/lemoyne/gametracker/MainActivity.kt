package edu.lemoyne.gametracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import edu.lemoyne.gametracker.ui.theme.AuraColors
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import edu.lemoyne.gametracker.ui.theme.GameTrackerTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GameTrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), containerColor = AuraColors.Background) { innerPadding ->
                    GamingTrackerApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun GamingTrackerApp(
    modifier: Modifier = Modifier,
    gameViewModel: GameViewModel = viewModel()
) {

    var showDetails by remember {
        mutableStateOf(false)
    }

    val games by gameViewModel.games
    val selectedGame by gameViewModel.selectedGame
    val isLoading by gameViewModel.isLoading
    val errorMessage by gameViewModel.errorMessage

    LaunchedEffect(Unit) {
        gameViewModel.loadGames()
    }
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        if (showDetails) {
            GameDetailsScreen(
                game = selectedGame,
                isLoading = isLoading,
                errorMessage = errorMessage,
                onBack = {
                    showDetails = false
                }
            )
        } else {
            GameListScreen(
                games = games,
                isLoading = isLoading,
                errorMessage = errorMessage,
                onGameClick = { gameId ->
                    gameViewModel.loadGameById(gameId)
                    showDetails = true
                }
            )
        }
    }
}


