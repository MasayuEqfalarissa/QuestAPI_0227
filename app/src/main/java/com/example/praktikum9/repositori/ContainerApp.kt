package com.example.praktikum9.repositori

import android.app.Application
import com.example.mydatasiswa.apiservice.ServiceApiSiswa
import com.example.praktikum9.apiservice.ServiceApiSiswa
import com.jakewharton.retrofit2.converter.kotlinx.serialization
.asConverterFactory
import kotlinx.serialization.json.Json
import retrofit2.Retrofit
interface ContainerApp {
    val repositoryDataSiswa : RepositoryDataSiswa
}

class DefaultContainerApp(toMediaType: String.() -> Unit) : ContainerApp{
    private val baseurl = "http://10.0.2.2/umyTI/"

//    val logging = HttpLoggingInterceptor().apply {
//        level = HttpLoggingInterceptor.Level.BODY
//    }
//    val klien = OkHttpClient.Builder()
//        .addInterceptor(logging)
//        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseurl)
        .addConverterFactory(
            Json {
                ignoreUnknownKeys = true
                prettyPrint = true
                isLenient = true
            }.asConverterFactory("application/json".toMediaType())
        )
//        .client(klien)
        .build()

    private val retrofitService : ServiceApiSiswa by lazy {
        retrofit.create(ServiceApiSiswa::class.java)
    }

    override val repositoryDataSiswa: RepositoryDataSiswa by lazy {
        JaringanRepositoryDataSiswa(retrofitService) }
}

class AplikasiDataSiswa : Application() {
    lateinit vamenyiapkan DefaultContainerApp pada kelas AplikasiDataSiswar container : ContainerApp
    override fun onCreate() {
        super.onCreate()
        this.container = DefaultContainerApp()
    }
}