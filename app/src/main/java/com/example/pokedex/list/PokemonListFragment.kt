package com.example.pokedex.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pokedex.databinding.FragmentPokemonListBinding

class PokemonListFragment : Fragment() {

    private var _binding: FragmentPokemonListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PokemonListViewModel by viewModels()

    private var currentPage = 0
    private val pokemonsInKanto = 151
    private val pageSize = 20
    private val maxPage = (pokemonsInKanto - 1) / pageSize

    private var adapter: PokemonAdapter? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPokemonListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recyclerPokemon.layoutManager = LinearLayoutManager(requireContext())

        adapter = PokemonAdapter { pokemon ->
            val action = PokemonListFragmentDirections.actionListToDetail(pokemon.id)
            findNavController().navigate(action)
        }

        binding.recyclerPokemon.adapter = adapter

        viewModel.pokemonList.observe(viewLifecycleOwner) { lista ->
            adapter?.submitList(lista ?: emptyList())
        }

        binding.btnPrev.setOnClickListener {
            if (currentPage > 0) {
                currentPage--
                loadPage()
            }
        }

        binding.btnNext.setOnClickListener {
            if (currentPage < maxPage) {
                currentPage++
                loadPage()
            }
        }

        loadPage()
    }

    private fun loadPage() {
        viewModel.loadPage(currentPage)
        binding.txtPage.text = "Página ${currentPage + 1} / ${maxPage + 1}"
        binding.btnPrev.isEnabled = currentPage > 0
        binding.btnNext.isEnabled = currentPage < maxPage
        binding.recyclerPokemon.scrollToPosition(0)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
