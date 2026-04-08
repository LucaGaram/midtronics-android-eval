package com.example.midtronicsandroideval.ui

sealed class CountryDetailState {
    data object UNINITIALIZED : CountryDetailState()
    data object LOADING : CountryDetailState()
    data class Success(val data: CountryDetail) : CountryDetailState()
    data class Error(val message: String) : CountryDetailState()
}