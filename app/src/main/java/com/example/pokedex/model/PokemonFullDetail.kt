package com.example.pokedex.model

data class PokemonFullDetail(
    val detail: PokemonDetailResponse,
    val species: PokemonSpeciesResponse,
    val evolutions: List<EvolutionStep>
)

data class EvolutionStep(
    val fromName: String,
    val fromId: Int,
    val toName: String,
    val toId: Int,
    val minLevel: Int?,
    val item: String?,
    val triggerName: String?
)
