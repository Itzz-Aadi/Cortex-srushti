package com.example.myapplication

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.unit.IntSize
import kotlin.math.max
import kotlin.random.Random

data class Bird(
    var position: Offset = Offset(100f, 300f),
    var velocity: Float = 0f
)

data class Pipe(
    var x: Float,
    val gapY: Float,
    val gapHeight: Float = 200f,
    var passed: Boolean = false
)

class FlappyBirdGame {
    var gameState by mutableStateOf(GameState.READY)
        private set

    var bird by mutableStateOf(Bird())
        private set

    var pipes by mutableStateOf(listOf<Pipe>())
        private set

    var score by mutableStateOf(0)
        private set

    private val gravity = 0.8f
    private val jumpVelocity = -15f
    private val birdRadius = 20f
    private val pipeWidth = 80f
    private val groundHeight = 80f
    private var screenWidth = 0
    private var screenHeight = 0

    fun setScreenSize(size: IntSize) {
        screenWidth = size.width
        screenHeight = size.height
        if (gameState == GameState.READY) {
            bird = Bird(position = Offset(100f, screenHeight / 2f))
        }
    }

    fun start() {
        if (gameState == GameState.READY || gameState == GameState.GAME_OVER) {
            reset()
            gameState = GameState.PLAYING
        }
    }

    fun jump() {
        if (gameState == GameState.PLAYING) {
            bird = bird.copy(velocity = jumpVelocity)
        } else if (gameState == GameState.READY) {
            start()
        }
    }

    fun update() {
        if (gameState != GameState.PLAYING) return

        // Update bird
        val newVelocity = bird.velocity + gravity
        val newY = max(0f, bird.position.y + newVelocity)

        // Check if bird hit ground or ceiling
        if (newY >= screenHeight - birdRadius - groundHeight || newY <= birdRadius) {
            gameOver()
            return
        }

        bird = bird.copy(
            position = Offset(bird.position.x, newY),
            velocity = newVelocity
        )

        // Update pipes
        val updatedPipes = pipes.map { pipe ->
            pipe.copy(x = pipe.x - 5f)
        }.toMutableList()

        // Remove off-screen pipes
        updatedPipes.removeAll { it.x < -pipeWidth }

        // Add new pipes
        if (updatedPipes.isEmpty() || updatedPipes.last().x < screenWidth - 300) {
            val gapY = Random.nextFloat() * (screenHeight - 400) + 200
            updatedPipes.add(Pipe(x = screenWidth.toFloat(), gapY = gapY))
        }

        // Check collisions and score
        updatedPipes.forEach { pipe ->
            if (checkCollision(pipe)) {
                gameOver()
                return
            }

            // Check if bird passed pipe
            if (!pipe.passed && bird.position.x > pipe.x + pipeWidth) {
                pipe.passed = true
                score++
            }
        }

        pipes = updatedPipes
    }

    private fun checkCollision(pipe: Pipe): Boolean {
        val birdRect = Rect(
            left = bird.position.x - birdRadius,
            top = bird.position.y - birdRadius,
            right = bird.position.x + birdRadius,
            bottom = bird.position.y + birdRadius
        )

        val pipeRect = Rect(
            left = pipe.x,
            top = 0f,
            right = pipe.x + pipeWidth,
            bottom = screenHeight.toFloat()
        )

        // Check if bird is in the x-range of the pipe
        if (birdRect.right > pipeRect.left && birdRect.left < pipeRect.right) {
            // Check if bird hit top or bottom pipe
            if (birdRect.top < pipe.gapY || birdRect.bottom > pipe.gapY + pipe.gapHeight) {
                return true
            }
        }

        return false
    }

    private fun gameOver() {
        gameState = GameState.GAME_OVER
    }

    private fun reset() {
        bird = Bird(position = Offset(100f, screenHeight / 2f))
        pipes = emptyList()
        score = 0
    }
}

enum class GameState {
    READY, PLAYING, GAME_OVER
}
