package com.example.midtronicsandroideval.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.midtronicsandroideval.domain.CountryDetailState
import com.example.midtronicsandroideval.model.CountryDetail
import com.example.midtronicsandroideval.repository.CountryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CountryViewModel : ViewModel() {
    private val _countryDetailState =
        MutableStateFlow<CountryDetailState>(CountryDetailState.UNINITIALIZED)
    val countryDetailState: StateFlow<CountryDetailState> = _countryDetailState

    init {
        _countryDetailState.value = CountryDetailState.Success(
            CountryDetail(
                name = "Mexico",
                capital = "Mexico City",
                population = "128M",
                area = "1.964M km²",
                region = "Americas",
                subregion = "North America"
            )
        )
    }

    fun loadCountry(name: String) {
        viewModelScope.launch {
            _countryDetailState.value = CountryDetailState.LOADING

            CountryRepository.getCountryDetail(name).onSuccess {
                _countryDetailState.value = CountryDetailState.Success(it)
            }.onFailure {
                _countryDetailState.value = CountryDetailState.Error(it.message ?: "Unknown error")
            }
        }
    }
}