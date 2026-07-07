package com.uopeople.bugtracker

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bug_tickets")
data class BugTicket(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val priority: String = "Low",
    val status: String = "Open",
    val creationDate: Long = System.currentTimeMillis(),
)