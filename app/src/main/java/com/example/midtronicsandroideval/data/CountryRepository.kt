package com.example.midtronicsandroideval.data

import com.example.midtronicsandroideval.ui.CountryDetail

object CountryRepository {
    suspend fun getCountryDetail(name: String): Result<CountryDetail> {
        return try {
            val countryDetail = parseCountryDetail(CountryApiService.fetchCountry(name))
            Result.success(countryDetail)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun parseCountryDetail(countryDetailDto: CountryDetailDto): CountryDetail {
        return CountryDetail(
            name = countryDetailDto.name.common,
            capital = countryDetailDto.capital?.firstOrNull(),
            population = countryDetailDto.population?.toString(),
            area = countryDetailDto.area?.toString(),
            region = countryDetailDto.region,
            subregion = countryDetailDto.subregion
        )
    }

}