package com.example.midtronicsandroideval.repository

import com.example.midtronicsandroideval.model.ApiCountry
import com.example.midtronicsandroideval.model.CountryDetail
import com.example.midtronicsandroideval.remote.CountryApiService

object CountryRepository {
    suspend fun getCountryDetail(name: String): Result<CountryDetail> {
        return try {
            val countryDetail = parseCountryDetail(CountryApiService.fetchCountry(name))
            Result.success(countryDetail)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun parseCountryDetail(apiCountry: ApiCountry): CountryDetail {
        return CountryDetail(
            name = apiCountry.name.common,
            capital = apiCountry.capital?.firstOrNull(),
            population = apiCountry.population?.toString(),
            area = apiCountry.area?.toString(),
            region = apiCountry.region,
            subregion = apiCountry.subregion
        )
    }

}