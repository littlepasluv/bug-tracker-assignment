package com.uopeople.bugtracker

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
@Suppress("unused")
interface BugTicketDao {

    // READ: Retrieve all tickets, ordered by newest first
    @Query("SELECT * FROM bug_tickets ORDER BY creationDate DESC")
    suspend fun getAllTickets(): List<BugTicket>

    // CREATE: Insert a new bug ticket. If the ID already exists, replace it.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTicket(ticket: BugTicket)

    // UPDATE: Modify an existing ticket
    @Update
    suspend fun updateTicket(ticket: BugTicket)

    // DELETE: Remove a ticket from the database
    @Delete
    suspend fun deleteTicket(ticket: BugTicket)
}