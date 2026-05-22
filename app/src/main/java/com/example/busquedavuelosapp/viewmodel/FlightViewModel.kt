package com.example.busquedavuelosapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.busquedavuelosapp.data.Airport
import com.example.busquedavuelosapp.data.Favorite
import com.example.busquedavuelosapp.data.FlightRepository
import com.example.busquedavuelosapp.data.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FlightViewModel(
    private val repository: FlightRepository,
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    // TEXTO DE BÚSQUEDA
    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText


    // AEROPUERTO SELECCIONADO
    private val _selectedAirport = MutableStateFlow<Airport?>(null)


    // SUGERENCIAS DE AUTOCOMPLETADO
    val airportSuggestions: StateFlow<List<Airport>> =
        _searchText
            .flatMapLatest { text ->

                if (text.isBlank()) {

                    repository.searchAirports("")
                } else {

                    repository.searchAirports(text)
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )


    // RUTAS DISPONIBLES
    val destinationAirports: StateFlow<List<Airport>> =
        _selectedAirport
            .flatMapLatest { airport ->

                if (airport == null) {

                    repository.getDestinationAirports("")
                } else {

                    repository.getDestinationAirports(
                        airport.iataCode
                    )
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    // FAVORITOS
    val favorites: StateFlow<List<Favorite>> =
        repository.getAllFavorites()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    init {
        loadSavedSearchText()
    }


    // ACTUALIZAR TEXTO
    fun updateSearchText(text: String) {
        _searchText.value = text
        saveSearchText(text)
    }


    // SELECCIONAR AEROPUERTO
    fun selectAirport(airport: Airport) {
        _selectedAirport.value = airport
        _searchText.value = airport.iataCode
    }

    // GUARDAR FAVORITO
    fun insertFavorite(
        departureCode: String,
        destinationCode: String
    ) {
        viewModelScope.launch {
            repository.insertFavorite(
                Favorite(
                    departureCode = departureCode,
                    destinationCode = destinationCode
                )
            )
        }
    }


    // ELIMINAR FAVORITO
    fun deleteFavorite(favorite: Favorite) {
        viewModelScope.launch {
            repository.deleteFavorite(favorite)
        }
    }


    // GUARDAR SEARCHTEXT EN DATASTORE
    private fun saveSearchText(text: String) {
        viewModelScope.launch {
            userPreferencesRepository.saveSearchText(text)
        }
    }


    // RECUPERAR SEARCHTEXT
    private fun loadSavedSearchText() {
        viewModelScope.launch {
            userPreferencesRepository.searchText.collect { savedText ->
                _searchText.value = savedText
            }
        }
    }
}