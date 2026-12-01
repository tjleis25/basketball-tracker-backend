package com.basketballtracker.dto

import jakarta.validation.constraints.Pattern

data class PlayerPatchRequest (
    @field:Pattern(
        regexp = ".*\\S.*",
        message = "must not be blank"
    )

    val name: String? = null,
    val position: String? = null
)
