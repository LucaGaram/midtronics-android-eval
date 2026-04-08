package com.example.midtronicsandroideval.viewmodel

import androidx.lifecycle.ViewModel
import com.example.midtronicsandroideval.model.CountryDetail

class CountryViewModel : ViewModel() {
    var countryDetail: CountryDetail? = null

    init {
        countryDetail = CountryDetail(
            name = "Mexico",
            capital = "Mexico City",
            population = "128M",
            area = "1.964M km²",
            region = "Americas",
            subregion = "North America"
        )
    }
}