package com.example.midtronicsandroideval.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.midtronicsandroideval.model.CountryDetail
import com.example.midtronicsandroideval.repository.CountryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CountryViewModel : ViewModel() {
    private val _countryDetail = MutableStateFlow<CountryDetail?>(null)
    val countryDetail: StateFlow<CountryDetail?> = _countryDetail

    init {
        _countryDetail.value = CountryDetail(
            name = "Mexico",
            capital = "Mexico City",
            population = "128M",
            area = "1.964M km²",
            region = "Americas",
            subregion = "North America"
        )
    }

    fun loadCountry(name: String) {
        viewModelScope.launch {
            val countryDetail = CountryRepository.getCountryDetail(name)
            _countryDetail.value = countryDetail.getOrNull()
        }
    }
}