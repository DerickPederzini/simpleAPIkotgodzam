package com.github.DerickPederzini.projeto820.data

import com.github.DerickPederzini.projeto820.data.api.RetrofitClient
import com.github.DerickPederzini.projeto820.data.model.Endereco
import retrofit2.Response

class EnderecoRepository {
    private val api = RetrofitClient.instance

    suspend fun getCep(cep: String) : Response<Endereco> = api.getCep(cep)
    suspend fun getAll() : Response<List<Endereco>> = api.getEnderecos()
    suspend fun createEndereco(endereco: Endereco) : Response<Endereco> = api.createEnderecos(endereco)
    suspend fun updateEndereco(id: Int, endereco: Endereco) : Response<Endereco> = api.updateEndereco(id, endereco)
    suspend fun deleteEndereco(id: Int) : Response<Unit> = api.deleteEndereco(id)

}