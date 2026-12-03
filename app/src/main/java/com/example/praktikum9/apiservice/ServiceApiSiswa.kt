package com.example.praktikum9.apiservice

import com.example.praktikum9.modeldata.DataSiswa
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ServiceApiSiswa {
    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa):retrofit2
    .Response<Void>

    @GET("baca1Teman.php/{id}")
    suspend fun getStatusSiswa(@query("id") id: Int): DataSiswa
}