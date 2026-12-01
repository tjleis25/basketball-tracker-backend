package com.basketballtracker.exception

import com.basketballtracker.dto.ApiErrorResponse
import com.basketballtracker.dto.FieldError
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.MethodArgumentNotValidException

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
        fun handleMethodArgumentNotValidException(ex: MethodArgumentNotValidException): ApiErrorResponse {
            return ApiErrorResponse(
                error = "VALIDATION_ERROR",
                message = "The request contains invalid data.",
                fieldErrors = ex.bindingResult.fieldErrors.map {
                    FieldError(
                        field = it.field,
                        message = it.defaultMessage ?: "Invalid value"
                    )
                }
            )
        }

    @ExceptionHandler(ResourceNotFoundException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun handleResourceNotFound(ex: ResourceNotFoundException): ApiErrorResponse {
        return ApiErrorResponse(
            error = "NOT_FOUND",
            message = ex.message ?: "Resource not found",
            fieldErrors = emptyList()
        )
    }
}
