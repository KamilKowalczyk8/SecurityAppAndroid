package com.example.apkanasecurity

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("character")
    suspend fun getAllCharacters(): CharacterListResponse

    @GET("character/{id}")
    suspend fun getCharacterById(@Path("id") characterId: Int): Character

    companion object {
        private const val BASE_URL = "https://rickandmortyapi.com/api/"

        fun create(): ApiService {
            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            return retrofit.create(ApiService::class.java)
        }
    }
}