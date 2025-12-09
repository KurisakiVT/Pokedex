package com.example.pokedex.list

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.pokedex.R
import com.example.pokedex.model.PokemonDetailResponse

class PokemonAdapter(
    private val onItemClick: (PokemonDetailResponse) -> Unit
) : ListAdapter<PokemonDetailResponse, PokemonAdapter.PokemonViewHolder>(DiffCallback) {

    object DiffCallback : DiffUtil.ItemCallback<PokemonDetailResponse>() {
        override fun areItemsTheSame(oldItem: PokemonDetailResponse, newItem: PokemonDetailResponse): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: PokemonDetailResponse, newItem: PokemonDetailResponse): Boolean {
            return oldItem == newItem
        }
    }

    inner class PokemonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val txtName = itemView.findViewById<TextView>(R.id.txtNombre)

        private val imgPokemon = itemView.findViewById<ImageView>(R.id.imgPokemon)

        fun bind(pokemon: PokemonDetailResponse) {

            txtName.text = pokemon.name.replaceFirstChar { it.uppercase() }

            val imgUrl =
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/${pokemon.id}.png"

            Glide.with(itemView.context)
                .load(imgUrl)
                .into(imgPokemon)

            itemView.setOnClickListener { onItemClick(pokemon) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PokemonViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pokemon, parent, false)
        return PokemonViewHolder(view)
    }

    override fun onBindViewHolder(holder: PokemonViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
