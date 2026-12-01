package com.basketballtracker

import org.junit.jupiter.api.Assertions.assertEquals
import com.basketballtracker.entity.Player
import com.basketballtracker.repository.PlayerRepository
import com.basketballtracker.service.PlayerService
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import org.junit.jupiter.api.Test

class PlayerServiceTest {

    private val playerRepository = mock(PlayerRepository::class.java)
    private val playerService = PlayerService(playerRepository)

    @Test
    fun `should return all players`() {

        val players = listOf(
            Player().apply {
                id = 1L
                name = "Jordan"
                position = "Shooting Guard"
            }
        )

        `when`(playerRepository.findAll()).thenReturn(players)

        val result = playerService.getAllPlayers()
        assertEquals("Jordan", result[0].name)
        assertEquals("Shooting Guard", result[0].position)
    }
}