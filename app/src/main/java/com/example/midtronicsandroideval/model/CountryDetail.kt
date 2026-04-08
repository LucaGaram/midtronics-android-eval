package com.example.midtronicsandroideval.model

data class CountryDetail(
    val name: String,
    val capital: String?,
    val population: String?,
    val area: String?,
    val region: String?,
    val subregion: String?
)

data class ApiCountry(
    val name: ApiCountryName,
    val capital: List<String>?,
    val population: Int?,
    val area: Double?,
    val region: String?,
    val subregion: String?
)

data class ApiCountryName(
    val common: String
)
