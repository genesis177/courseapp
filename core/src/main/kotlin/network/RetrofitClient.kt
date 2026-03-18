package network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://mockapi.example.com/") // заменить на настоящий API
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    val api: CoursesApi by lazy { retrofit.create(CoursesApi::class.java) }
}