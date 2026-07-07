package com.uopeople.bugtracker

import retrofit2.Response
import retrofit2.http.*

@Suppress("unused")
interface BugTrackerApi {

    // Retrieve all tickets from the remote server
    @GET("tickets")
    suspend fun getRemoteTickets(): Response<List<BugTicket>>

    // Push a newly created ticket to the remote server
    @POST("tickets")
    suspend fun createRemoteTicket(@Body ticket: BugTicket): Response<BugTicket>

    // Update an existing ticket on the server
    @PUT("tickets/{id}")
    suspend fun updateRemoteTicket(@Path("id") id: Int, @Body ticket: BugTicket): Response<BugTicket>

    // Delete a ticket from the server
    @DELETE("tickets/{id}")
    suspend fun deleteRemoteTicket(@Path("id") id: Int): Response<Unit>
}