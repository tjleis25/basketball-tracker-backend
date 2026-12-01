package com.basketballtracker

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class BasketballTrackerApplication

fun main(args: Array<String>) {
	runApplication<BasketballTrackerApplication>(*args)
}
