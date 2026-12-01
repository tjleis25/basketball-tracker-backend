package com.basketballtracker.dto

import jakarta.validation.constraints.NotBlank

data class PlayerRequest(
    @field:NotBlank
    val name: String,

    val position: String? = null
)