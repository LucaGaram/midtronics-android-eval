package com.example.midtronicsandroideval.repository

import com.example.midtronicsandroideval.model.CountryDetail
import com.example.midtronicsandroideval.remote.CountryApiService

object CountryRepository {
    suspend fun getCountryDetail(name: String): Result<CountryDetail> {
        return try {
            val countryDetail: CountryDetail = CountryApiService.fetchCountry(name)
            Result.success(countryDetail)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}