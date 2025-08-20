package com.github.DerickPederzini.projeto820.data.api

import com.github.DerickPederzini.projeto820.data.model.Endereco
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @GET("cep/{cep}")
    suspend fun getCep(@Path("cep") cep: String) : Response<Endereco>

    @GET("addresses")
    suspend fun getEnderecos() : Response<List<Endereco>>

    @POST("addresses")
    suspend fun createEnderecos(@Body address: Endereco) : Response<Endereco>

    @GET("addresses/{id}")
    suspend fun updateEndereco(@Path("id") id: Int, @Body address: Endereco) : Response<Endereco>

    @GET("addresses/{id}")
    suspend fun deleteEndereco(@Path("id") id: Int) : Response<Unit>
}