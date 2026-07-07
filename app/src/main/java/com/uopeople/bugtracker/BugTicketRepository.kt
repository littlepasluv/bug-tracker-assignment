package com.uopeople.bugtracker

import android.util.Log

@Suppress("unused")
class BugTicketRepository(
    private val localDao: BugTicketDao,
    private val remoteApi: BugTrackerApi,
) {
    // Attempt to sync a new ticket to the server
    suspend fun submitTicket(ticket: BugTicket): Resource<Unit> {
        return try {
            // Step 1: Push to the remote server
            val response = remoteApi.createRemoteTicket(ticket)

            if (response.isSuccessful) {
                // If successful, also save a copy to the local SQLite database
                localDao.insertTicket(ticket)
                Resource.Success(Unit)
            } else {
                // The server rejected it (e.g., 404 or 500 error)
                fallbackToLocal(ticket, "Server Error: ${response.code()}")
            }
        } catch (e: Exception) {
            // Step 2: Network failure (e.g., airplane mode). Catch the crash!
            fallbackToLocal(ticket, "Network connection failed: ${e.message}. Saved offline.")
        }
    }

    // Helper function to handle the offline fallback
    private suspend fun fallbackToLocal(ticket: BugTicket, errorMessage: String): Resource<Unit> {
        Log.e("BugTrackerRepo", errorMessage)

        // Save it locally so the user doesn't lose their typing
        localDao.insertTicket(ticket)

        // Return the generic error state so the UI can show a "Saved Offline" toast
        return Resource.Error(errorMessage)
    }
}