package com.example.midtronicsandroideval.domain

import com.example.midtronicsandroideval.model.CountryDetail

sealed class CountryDetailState {
    data object UNINITIALIZED : CountryDetailState()
    data object LOADING : CountryDetailState()
    data class Success(val data: CountryDetail) : CountryDetailState()
    data class Error(val message: String) : CountryDetailState()
}