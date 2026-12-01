package com.basketballtracker.repository

import com.basketballtracker.entity.Player
import org.springframework.data.jpa.repository.JpaRepository

interface PlayerRepository : JpaRepository<Player, Long>   {
}