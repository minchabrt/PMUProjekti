package com.example.liska.catalog

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.NavDirections
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.liska.LiskaApp
import com.example.liska.R
import com.example.liska.databinding.FragmentCatalogBinding
import com.example.liska.ui.ShopViewModelFactory

class CatalogFragment : Fragment(R.layout.fragment_catalog) {
    private val model: CatalogViewModel by viewModels {
        ShopViewModelFactory((requireActivity().application as LiskaApp).repository)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentCatalogBinding.bind(view)
        binding.lifecycleOwner = viewLifecycleOwner
        binding.vm = model
        val adapter = PlantAdapter { id -> open(CatalogFragmentDirections.openDetails(id)) }
        val columns = (resources.configuration.screenWidthDp / 165).coerceIn(1, 5)
        val gridLayout = GridLayoutManager(requireContext(), columns)
        binding.grid.layoutManager = gridLayout
        binding.grid.adapter = adapter
        model.items.observe(viewLifecycleOwner) { plants ->
            val previousFirst = adapter.currentList.firstOrNull()?.id
            adapter.submitList(plants) {
                if (plants.isNotEmpty() && plants.first().id != previousFirst) {
                    gridLayout.scrollToPositionWithOffset(0, 0)
                }
            }
            binding.empty.isVisible = plants.isEmpty()
        }
        binding.add.setOnClickListener {
            model.query.value = ""
            open(CatalogFragmentDirections.openEditor(0L))
        }
    }

    private fun open(direction: NavDirections) {
        val nav = findNavController()
        if (nav.currentDestination?.id == R.id.catalogFragment) {
            nav.navigate(direction)
        }
    }
}
