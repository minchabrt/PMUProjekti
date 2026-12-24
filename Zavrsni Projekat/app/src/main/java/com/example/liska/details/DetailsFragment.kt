package com.example.liska.details

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.liska.LiskaApp
import com.example.liska.R
import com.example.liska.databinding.FragmentDetailsBinding
import com.example.liska.ui.ShopViewModelFactory
import com.example.liska.ui.showPlant

class DetailsFragment : Fragment(R.layout.fragment_details) {
    private val args: DetailsFragmentArgs by navArgs()
    private val model: DetailsViewModel by viewModels {
        ShopViewModelFactory((requireActivity().application as LiskaApp).repository, args.plantId)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentDetailsBinding.bind(view)
        val nav = findNavController()
        binding.back.setOnClickListener { nav.popBackStack() }
        binding.edit.setOnClickListener {
            if (nav.currentDestination?.id == R.id.detailsFragment) {
                nav.navigate(DetailsFragmentDirections.editPlant(args.plantId))
            }
        }
        model.plant.observe(viewLifecycleOwner) { plant ->
            if (plant == null) {
                nav.popBackStack(R.id.catalogFragment, false)
                return@observe
            }
            binding.plant = plant
            binding.illustration.showPlant(plant.category)
            binding.group.text = resources.getStringArray(R.array.groups)[plant.category]
        }
    }
}
