package edu.lemoyne.gametracker

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {

    private val repository = GameRepository()

    var games = mutableStateOf<List<Game>>(emptyList())
        private set

    var selectedGame = mutableStateOf<Game?>(null)
        private set

    var isLoading = mutableStateOf(false)
        private set

    var errorMessage = mutableStateOf<String?>(null)
        private set

    // GET: Retrieve all games
    fun loadGames() {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null

            try {
                games.value = repository.getGames()
            } catch (e: Exception) {
                errorMessage.value = e.message ?: "Unable to load games."
            } finally {
                isLoading.value = false
            }
        }
    }

    // GET: Retrieve one game by ID
    fun loadGameById(id: Int) {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            selectedGame.value = null

            try {
                selectedGame.value = repository.getGameById(id)

                if (selectedGame.value == null) {
                    errorMessage.value = "Game not found."
                }
            } catch (e: Exception) {
                errorMessage.value = e.message ?: "Unable to load game details."
            } finally {
                isLoading.value = false
            }
        }
    }
}