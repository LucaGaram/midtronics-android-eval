package com.example.midtronicsandroideval.data

data class CountryDetailDto(
    val name: CountryDetailDtoName,
    val capital: List<String>?,
    val population: Int?,
    val area: Double?,
    val region: String?,
    val subregion: String?
)

data class CountryDetailDtoName(
    val common: String
)