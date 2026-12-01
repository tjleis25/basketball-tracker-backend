package com.basketballtracker.dto

import java.time.LocalDateTime

data class PlayerResponse (
    val id: Long,
    val name: String,
    val position: String?,
    val createdAt: LocalDateTime,
)