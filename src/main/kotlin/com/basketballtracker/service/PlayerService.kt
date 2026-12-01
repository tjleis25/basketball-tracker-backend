package com.basketballtracker.service

import com.basketballtracker.dto.PlayerResponse
import com.basketballtracker.dto.PlayerPatchRequest
import com.basketballtracker.dto.PlayerRequest
import com.basketballtracker.entity.Player
import com.basketballtracker.repository.PlayerRepository
import com.basketballtracker.exception.ResourceNotFoundException
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class PlayerService(
    private val playerRepository: PlayerRepository
) {

    fun createPlayer(request: PlayerRequest): PlayerResponse {
        val player = Player()

        player.name = request.name
        player.position = request.position

        return toResponse(playerRepository.save(player))
    }

    fun getAllPlayers(): List<PlayerResponse> {
        return playerRepository.findAll().map { player ->
            toResponse(player)
        }
    }

    fun updatePlayer(id: Long, request: PlayerRequest): PlayerResponse {
        val player = playerRepository.findByIdOrNull(id)
            ?: throw ResourceNotFoundException("Player not found")

        player.name = request.name
        player.position = request.position

        return toResponse(playerRepository.save(player))
    }

    fun deletePlayer(id: Long) {
        val player = playerRepository.findByIdOrNull(id)
            ?: throw ResourceNotFoundException("Player not found")
        playerRepository.delete(player)
    }

    fun patchPlayer(id: Long, request: PlayerPatchRequest): PlayerResponse {
        val player = playerRepository.findByIdOrNull(id)
            ?: throw ResourceNotFoundException("Player not found")

        // Update only the fields provided
        request.name?.let {
            player.name = it
        }

        request.position?.let {
            player.position = it
        }

        return toResponse(playerRepository.save(player))
    }

    private fun toResponse(player: Player): PlayerResponse {
        return PlayerResponse(
            id = player.id!!,
            name = player.name,
            position = player.position,
            createdAt = player.createdAt,
        )
    }
}