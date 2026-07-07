package com.uopeople.bugtracker

// Using a generic type <T> allows this to wrap ANY kind of data while maintaining type safety
sealed class Resource<out T> {
    data class Success<out T>(val data: T) : Resource<T>()
    data class Error(val message: String, val cause: Exception? = null) : Resource<Nothing>()
    @Suppress("unused")
    object Loading : Resource<Nothing>()
}