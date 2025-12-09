package com.example.pokedex.model

data class PokemonSpeciesResponse(
    val base_happiness: Int,
    val capture_rate: Int,
    val color: NamedAPIResource,
    val egg_groups: List<NamedAPIResource>,
    val evolution_chain: EvolutionChainUrl,
    val evolves_from_species: NamedAPIResource?,
    val flavor_text_entries: List<FlavorTextEntry>,
    val form_descriptions: List<Any>,
    val forms_switchable: Boolean,
    val gender_rate: Int,
    val genera: List<Genus>,
    val generation: NamedAPIResource,
    val growth_rate: NamedAPIResource,
    val habitat: NamedAPIResource?,
    val has_gender_differences: Boolean,
    val hatch_counter: Int,
    val id: Int,
    val is_baby: Boolean,
    val is_legendary: Boolean,
    val is_mythical: Boolean,
    val name: String,
    val names: List<Name>,
    val order: Int,
    val pal_park_encounters: List<Any>,
    val pokedex_numbers: List<PokedexNumber>,
    val shape: NamedAPIResource?,
    val varieties: List<Variety>
)

data class EvolutionChainUrl(
    val url: String
)

data class FlavorTextEntry(
    val flavor_text: String,
    val language: NamedAPIResource,
    val version: NamedAPIResource
)

data class Genus(
    val genus: String,
    val language: NamedAPIResource
)

data class Name(
    val language: NamedAPIResource,
    val name: String
)

data class PokedexNumber(
    val entry_number: Int,
    val pokedex: NamedAPIResource
)

data class Variety(
    val is_default: Boolean,
    val pokemon: NamedAPIResource
)

data class NamedAPIResource(
    val name: String,
    val url: String
)
