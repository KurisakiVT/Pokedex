package com.example.pokedex.list

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.model.PokemonDetailResponse
import com.example.pokedex.model.PokemonResult
import com.example.pokedex.repository.PokemonRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class PokemonListViewModel : ViewModel() {

    private val repository = PokemonRepository()

    // 🔥 Ahora LiveData devuelve detalles completos
    val pokemonList = MutableLiveData<List<PokemonDetailResponse>>()

    fun loadPage(page: Int) {
        val limit = 20
        val offset = page * limit

        if (offset >= 151) return

        viewModelScope.launch {

            val response = repository.getPokemonList(limit, offset)
            val results: List<PokemonResult> = response.results

            val detailedList = results.map { basic ->
                async {
                    val id = basic.url.trimEnd('/').split("/").last().toInt()

                    repository.getPokemonDetail(id)
                }
            }.map { it.await() }

            pokemonList.value = detailedList
        }
    }
}
