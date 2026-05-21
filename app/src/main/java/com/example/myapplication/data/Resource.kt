package com.example.myapplication.data

/**
 * A simple wrapper that models the three states a UI cares about while
 * loading data: in-flight, succeeded with [data], or failed with a [message].
 */
sealed class Resource<out T> {
    data object Loading : Resource<Nothing>()
    data class Success<T>(val data: T) : Resource<T>()
    data class Error(val message: String) : Resource<Nothing>()
}
