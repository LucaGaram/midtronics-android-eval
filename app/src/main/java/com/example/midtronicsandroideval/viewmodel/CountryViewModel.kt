package com.example.midtronicsandroideval.viewmodel

import androidx.lifecycle.ViewModel
import com.example.midtronicsandroideval.model.CountryDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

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
        _countryDetail.value = CountryDetail(
            name = name,
            capital = "",
            population = "",
            area = "",
            region = "",
            subregion = ""
        )
    
    }
}