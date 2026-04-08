package com.example.midtronicsandroideval.remote

import androidx.core.text.htmlEncode
import com.example.midtronicsandroideval.model.ApiCountry
import com.example.midtronicsandroideval.model.CountryDetail
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Path
import java.security.cert.X509Certificate
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

object CountryApiService {

    private const val BASE_URL = "https://restcountries.com/"
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(getUnsafeOkHttpClient())
        .build()
    private val service = retrofit.create(CountryApi::class.java)


    suspend fun fetchCountry(name: String): CountryDetail {
        val countryJson = fetchCountryFromApi(name)
        return parseCountryDetail(countryJson)
    }

    private suspend fun fetchCountryFromApi(name: String): String {
        return withContext(Dispatchers.IO) {
            service.getCountryJson(name.htmlEncode()).string()
        }
    }

    private fun parseCountryDetail(countryJson: String): CountryDetail {
        val listType = object : TypeToken<List<ApiCountry>>() {}.type
        val apiCountries: List<ApiCountry> = Gson().fromJson(countryJson, listType)

        if (apiCountries.isEmpty()) {
            throw Exception("Country not found")
        }

        return apiCountries.first().let { country ->
            CountryDetail(
                name = country.name.common,
                capital = country.capital.firstOrNull().orEmpty(),
                population = country.population.toString(),
                area = country.area.toString(),
                region = country.region,
                subregion = country.subregion
            )
        }
    }

    interface CountryApi {
        @GET("/v3.1/name/{name}")
        suspend fun getCountryJson(@Path("name") name: String): ResponseBody
    }

    private fun getUnsafeOkHttpClient(): OkHttpClient {
        val trustAllCerts = arrayOf<TrustManager>(
            object : X509TrustManager {
                override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) =
                    Unit

                override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) =
                    Unit

                override fun getAcceptedIssuers(): Array<X509Certificate> = arrayOf()
            }
        )

        val sslContext = SSLContext.getInstance("TLS")
        sslContext.init(null, trustAllCerts, java.security.SecureRandom())

        return OkHttpClient.Builder()
            .sslSocketFactory(sslContext.socketFactory, trustAllCerts[0] as X509TrustManager)
            .hostnameVerifier { _, _ -> true }
            .build()
    }

    private const val COUNTRY_MOCK_API_RESPONSE =
        """
        [{"tld":[".bw"],"cca2":"BW","ccn3":"072","cca3":"BWA","cioc":"BOT","independent":true,"status":"officially-assigned","unMember":true,"idd":{"root":"+2","suffixes":["67"]},"capital":["Gaborone"],"altSpellings":["BW","Republic of Botswana","Lefatshe la Botswana"],"region":"Africa","subregion":"Southern Africa","landlocked":true,"borders":["NAM","ZAF","ZMB","ZWE"],"area":582000.0,"maps":{"googleMaps":"https://goo.gl/maps/E364KeLy6N4JwxwQ8","openStreetMaps":"https://www.openstreetmap.org/relation/1889339"},"population":2359609,"fifa":"BOT","car":{"signs":["BW"],"side":"left"},"timezones":["UTC+02:00"],"continents":["Africa"],"flag":"\uD83C\uDDE7\uD83C\uDDFC","name":{"common":"Botswana","official":"Republic of Botswana","nativeName":{"eng":{"official":"Republic of Botswana","common":"Botswana"},"tsn":{"official":"Lefatshe la Botswana","common":"Botswana"}}},"currencies":{"BWP":{"symbol":"P","name":"Botswana pula"}},"languages":{"eng":"English","tsn":"Tswana"},"latlng":[-22.0,24.0],"demonyms":{"eng":{"f":"Motswana","m":"Motswana"},"fra":{"f":"Botswanaise","m":"Botswanais"}},"translations":{"ara":{"official":"Ø¬Ù…Ù‡ÙˆØ±ÙŠØ© Ø¨ÙˆØªØ³ÙˆØ§Ù†Ø§","common":"Ø¨ÙˆØªØ³ÙˆØ§Ù†Ø§"},"bre":{"official":"Republik Botswana","common":"Botswana"},"ces":{"official":"BotswanskÃ¡ republika","common":"Botswana"},"cym":{"official":"Republic of Botswana","common":"Botswana"},"deu":{"official":"Republik Botsuana","common":"Botswana"},"est":{"official":"Botswana Vabariik","common":"Botswana"},"fin":{"official":"Botswanan tasavalta","common":"Botswana"},"fra":{"official":"RÃ©publique du Botswana","common":"Botswana"},"hrv":{"official":"Republika Bocvana","common":"Bocvana"},"hun":{"official":"Botswanai KÃ¶ztÃ¡rsasÃ¡g","common":"Botswana"},"ind":{"official":"Republik Botswana","common":"Botswana"},"ita":{"official":"Repubblica del Botswana","common":"Botswana"},"jpn":{"official":"ãƒœãƒ„ãƒ¯ãƒŠå…±å’Œå›½","common":"ãƒœãƒ„ãƒ¯ãƒŠ"},"kor":{"official":"ë³´ì¸ ì™€ë‚˜ ê³µí™”êµ­","common":"ë³´ì¸ ì™€ë‚˜"},"nld":{"official":"Republiek Botswana","common":"Botswana"},"per":{"official":"Ø¬Ù…Ù‡ÙˆØ±ÛŒ Ø¨ÙˆØªØ³ÙˆØ§Ù†Ø§","common":"Ø¨ÙˆØªØ³ÙˆØ§Ù†Ø§"},"pol":{"official":"Republika Botswany","common":"Botswana"},"por":{"official":"RepÃºblica do Botswana","common":"Botswana"},"rus":{"official":"Ð ÐµÑÐ¿ÑƒÐ±Ð»Ð¸ÐºÐ° Ð‘Ð¾Ñ‚ÑÐ²Ð°Ð½Ð°","common":"Ð‘Ð¾Ñ‚ÑÐ²Ð°Ð½Ð°"},"slk":{"official":"BotswanskÃ¡ republika","common":"Botswana"},"spa":{"official":"RepÃºblica de Botswana","common":"Botswana"},"srp":{"official":"Ð ÐµÐ¿ÑƒÐ±Ð»Ð¸ÐºÐ° Ð‘Ð¾Ñ†Ð²Ð°Ð½Ð°","common":"Ð‘Ð¾Ñ†Ð²Ð°Ð½Ð°"},"swe":{"official":"Republiken Botswana","common":"Botswana"},"tur":{"official":"Botsvana Cumhuriyeti","common":"Botsvana"},"urd":{"official":"Ø¬Ù…ÛÙˆØ±ÛŒÛ Ø¨ÙˆÙ¹Ø³ÙˆØ§Ù†Ø§","common":"Ø¨ÙˆÙ¹Ø³ÙˆØ§Ù†Ø§"},"zho":{"official":"åšèŒ¨ç“¦çº³å…±å’Œå›½","common":"åšèŒ¨ç“¦çº³"}},"gini":{"2015":53.3},"flags":{"png":"https://flagcdn.com/w320/bw.png","svg":"https://flagcdn.com/bw.svg","alt":"The flag of Botswana has a light blue field with a white-edged black horizontal band across its center."},"coatOfArms":{"png":"https://mainfacts.com/media/images/coats_of_arms/bw.png","svg":"https://mainfacts.com/media/images/coats_of_arms/bw.svg"},"startOfWeek":"monday","capitalInfo":{"latlng":[-24.63,25.9]},"postalCode":{"format":null,"regex":null}}]
        """
}
