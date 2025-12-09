package com.example.pokedex.model

data class PokemonDetailResponse(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val types: List<PokemonTypeSlot>,
    val stats: List<PokemonStat>,
    val sprites: Sprites
)

data class PokemonTypeSlot(
    val slot: Int,
    val type: NamedAPIResource
)

data class PokemonStat(
    val base_stat: Int,
    val stat: NamedAPIResource
)

data class Sprites(
    val front_default: String?,
    val other: OtherSprites?
)

data class OtherSprites(
    val official_artwork: OfficialArtwork?
)

data class OfficialArtwork(
    val front_default: String?
)
