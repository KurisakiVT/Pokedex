package com.example.pokedex.detail

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.model.PokemonDetailResponse
import com.example.pokedex.repository.PokemonRepository
import kotlinx.coroutines.launch

class PokemonDetailViewModel : ViewModel() {

    private val repository = PokemonRepository()

    val detail = MutableLiveData<PokemonDetailResponse>()
    val isLoading = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String>()

    fun loadPokemon(id: Int) {
        viewModelScope.launch {
            try {
                isLoading.value = true

                val response = repository.getPokemonDetail(id)

                detail.value = response

            } catch (e: Exception) {
                errorMessage.value = "Error: ${e.message}"
            } finally {
                isLoading.value = false
            }
        }
    }
}
