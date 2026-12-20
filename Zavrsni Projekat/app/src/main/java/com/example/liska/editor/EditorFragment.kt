package com.example.liska.editor

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.liska.LiskaApp
import com.example.liska.R
import com.example.liska.databinding.FragmentEditorBinding
import com.example.liska.editor.EditorViewModel.State
import com.example.liska.editor.PlantForm.Field
import com.example.liska.ui.ShopViewModelFactory
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class EditorFragment : Fragment(R.layout.fragment_editor) {
    private val args: EditorFragmentArgs by navArgs()
    private val model: EditorViewModel by viewModels {
        ShopViewModelFactory((requireActivity().application as LiskaApp).repository, args.plantId)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentEditorBinding.bind(view)
        binding.lifecycleOwner = viewLifecycleOwner
        binding.vm = model
        binding.back.setOnClickListener { findNavController().popBackStack() }
        binding.delete.isVisible = model.editing
        binding.delete.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.delete)
                .setMessage(getString(R.string.confirm, model.name.value))
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.delete) { _, _ -> model.delete() }
                .show()
        }
        model.errors.observe(viewLifecycleOwner) { invalid ->
            val fields = listOf(
                Triple(Field.NAME, binding.nameBox, R.string.required),
                Triple(Field.HEIGHT, binding.heightBox, R.string.positive),
                Triple(Field.PRICE, binding.priceBox, R.string.positive),
                Triple(Field.STOCK, binding.stockBox, R.string.quantity_error)
            )
            for ((field, box, message) in fields) {
                box.error = if (field in invalid) getString(message) else null
            }
            fields.firstOrNull { it.first in invalid }?.second?.editText?.requestFocus()
        }
        model.state.observe(viewLifecycleOwner) { state ->
            val ready = state == State.READY || state == State.WRITE_ERROR
            binding.form.isVisible = ready
            binding.save.isEnabled = ready
            binding.message.isVisible = state == State.LOAD_ERROR || state == State.WRITE_ERROR
            when (state) {
                State.LOAD_ERROR -> binding.message.setText(R.string.load_error)
                State.WRITE_ERROR -> binding.message.setText(R.string.write_error)
                State.DONE -> findNavController().popBackStack()
                else -> Unit
            }
        }
    }
}
