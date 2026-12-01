package com.basketballtracker.dto

data class ApiErrorResponse (
    val error: String,
    val message: String,
    val fieldErrors: List<FieldError>
)

data class FieldError (
    val field: String,
    val message: String,
)
