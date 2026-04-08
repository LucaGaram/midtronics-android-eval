package com.example.midtronicsandroideval.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.midtronicsandroideval.data.CountryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CountryViewModel : ViewModel() {
    private val _countryDetailState =
        MutableStateFlow<CountryDetailState>(CountryDetailState.UNINITIALIZED)
    val countryDetailState: StateFlow<CountryDetailState> = _countryDetailState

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