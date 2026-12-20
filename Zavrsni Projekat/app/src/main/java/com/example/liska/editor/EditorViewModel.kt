package com.example.liska.editor

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.liska.data.PlantRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class EditorViewModel(
    private val repository: PlantRepository,
    private val id: Long
) : ViewModel() {
    val editing = id != 0L
    val name = MutableLiveData("")
    val category = MutableLiveData(0)
    val height = MutableLiveData("")
    val price = MutableLiveData("")
    val stock = MutableLiveData("")
    val description = MutableLiveData("")
    private val _errors = MutableLiveData<Set<PlantForm.Field>>(emptySet())
    val errors: LiveData<Set<PlantForm.Field>> = _errors

    enum class State { LOADING, READY, SAVING, DONE, LOAD_ERROR, WRITE_ERROR }
    private val _state = MutableLiveData(if (editing) State.LOADING else State.READY)
    val state: LiveData<State> = _state

    init {
        if (editing) viewModelScope.launch {
            try {
                val plant = checkNotNull(repository.find(id))
                name.value = plant.name
                category.value = plant.category
                height.value = plant.heightCm.toString()
                price.value = plant.priceRsd.toString()
                stock.value = plant.stock.toString()
                description.value = plant.description
                _state.value = State.READY
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = State.LOAD_ERROR
            }
        }
    }

    fun save() {
        val form = PlantForm(name.value.orEmpty(), category.value ?: 0, height.value.orEmpty(),
            price.value.orEmpty(), stock.value.orEmpty(), description.value.orEmpty())
        val invalid = form.errors()
        _errors.value = invalid
        if (invalid.isEmpty()) write { repository.save(form.toPlant(id)) }
    }

    fun delete() {
        if (editing) write { repository.delete(id) }
    }

    private fun write(action: suspend () -> Unit) {
        if (_state.value != State.READY && _state.value != State.WRITE_ERROR) return
        _state.value = State.SAVING
        viewModelScope.launch {
            try {
                action()
                _state.value = State.DONE
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = State.WRITE_ERROR
            }
        }
    }
}
