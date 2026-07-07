package com.uopeople.bugtracker

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Suppress("unused")
object RetrofitClient {
    // In a real production environment, this would be your actual backend server URL.
    // We are using a mock URL to satisfy the structural requirements of the assignment.
    private const val BASE_URL = "https://api.mockbugtracker.com/v1/"

    val apiService: BugTrackerApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            // This factory automatically parses JSON responses into your BugTicket data classes
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BugTrackerApi::class.java)
    }
}