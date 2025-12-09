package com.example.pokedex.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.example.pokedex.databinding.FragmentPokemonDetailBinding

class PokemonDetailFragment : Fragment() {

    private var _binding: FragmentPokemonDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PokemonDetailViewModel by viewModels()
    private val args: PokemonDetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPokemonDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val pokemonId = args.pokemonId

        viewModel.detail.observe(viewLifecycleOwner) { pokemon ->

            if (pokemon == null) return@observe

            binding.txtPokemonName.text = pokemon.name.replaceFirstChar { it.uppercase() }

            binding.txtPokemonNumber.text = "#${pokemon.id}"

            val imgUrl =
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/${pokemon.id}.png"

            Glide.with(requireContext())
                .load(imgUrl)
                .into(binding.imgPokemonDetail)

            val types = pokemon.types.joinToString(" / ") { slot ->
                slot.type.name.replaceFirstChar { c -> c.uppercase() }
            }
            binding.txtTypesValue.text = types

            binding.txtWeightValue.text = "${pokemon.weight / 10.0} kg"

            binding.txtHeightValue.text = "${pokemon.height / 10.0} m"

            val stats = pokemon.stats.joinToString("\n") { s ->
                "${s.stat.name.uppercase()}: ${s.base_stat}"
            }
            binding.txtStatsValue.text = stats
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { msg ->
            binding.txtPokemonName.text = msg
        }

        viewModel.loadPokemon(pokemonId)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
