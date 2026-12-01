package com.basketballtracker.controller

import com.basketballtracker.dto.PlayerResponse
import com.basketballtracker.dto.PlayerPatchRequest
import com.basketballtracker.dto.PlayerRequest
import com.basketballtracker.service.PlayerService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RequestBody

@RestController
class PlayerController(
    private val playerService: PlayerService
) {

    @GetMapping("/api/players")
    fun getPlayers(): List<PlayerResponse> {
        return playerService.getAllPlayers()
    }

    @PostMapping("/api/players")
    fun createPlayer(
        @RequestBody @Valid request: PlayerRequest
    ): PlayerResponse {
        return playerService.createPlayer(request)
    }

    @PutMapping("/api/players/{id}")
    fun updatePlayer(
        @PathVariable id: Long,
        @RequestBody @Valid request: PlayerRequest
    ): PlayerResponse {
        return playerService.updatePlayer(id, request)
    }

    @PatchMapping("/api/players/{id}")
    fun patchPlayer(
        @PathVariable id: Long,
        @RequestBody @Valid request: PlayerPatchRequest
    ): PlayerResponse {
        return playerService.patchPlayer(id, request)
    }

    @DeleteMapping("/api/players/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deletePlayer(@PathVariable id: Long) {
        playerService.deletePlayer(id)
    }
}