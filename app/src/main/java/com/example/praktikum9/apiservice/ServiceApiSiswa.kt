package com.example.praktikum9.apiservice

import com.example.praktikum9.modeldata.DataSiswa
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT

interface ServiceApiSiswa {
    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa):retrofit2
    .Response<Void>

    @GET("baca1Teman.php/{id}")
    suspend fun getStatuSiswa(@query("id") id: Int): DataSiswa

    @PUT("editTM.php/{id}")
    suspend fun editSatuSiswa(@query"id") id:Int,@Body dataSiswa: DataSiswa):retrofit2.Response<Void>
}