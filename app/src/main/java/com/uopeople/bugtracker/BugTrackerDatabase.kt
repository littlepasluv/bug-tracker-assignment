package com.uopeople.bugtracker

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// The annotation defines the tables (entities) and the database version
@Database(entities = [BugTicket::class], version = 1, exportSchema = false)
@Suppress("unused")
abstract class BugTrackerDatabase : RoomDatabase() {

    // Connects the database to your DAO
    abstract fun bugTicketDao(): BugTicketDao

    // The companion object ensures only one instance of the database is ever created
    companion object {
        @Volatile
        private var INSTANCE: BugTrackerDatabase? = null

        fun getDatabase(context: Context): BugTrackerDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BugTrackerDatabase::class.java,
                    "bug_tracker_database",
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}