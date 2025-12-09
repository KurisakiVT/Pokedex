package com.example.pokedex.repository

import com.example.pokedex.network.RetrofitInstance

class PokemonRepository {

    /** Obtiene lista de pokemones */
    suspend fun getPokemonList(limit: Int, offset: Int) =
        RetrofitInstance.api.getPokemonList(limit, offset)

    /** Obtiene detalles del pokemon */
    suspend fun getPokemonDetail(id: Int) =
        RetrofitInstance.api.getPokemonDetail(id)

    /** Obtiene la información species (donde viene la evolution-chain URL) */
    suspend fun getPokemonSpecies(id: Int) =
        RetrofitInstance.api.getPokemonSpecies(id)
}
