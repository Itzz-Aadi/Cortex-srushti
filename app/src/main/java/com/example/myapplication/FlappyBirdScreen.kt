package com.example.myapplication

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

@Composable
fun FlappyBirdScreen() {
    val game = remember { FlappyBirdGame() }
    var screenSize by remember { mutableStateOf(IntSize.Zero) }

    // Game loop
    LaunchedEffect(game.gameState) {
        while (isActive && game.gameState == GameState.PLAYING) {
            game.update()
            delay(16) // ~60 FPS
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF87CEEB), // Sky blue
                        Color(0xFF98D8E8)
                    )
                )
            )
            .clickable(
                onClick = { game.jump() },
                indication = null,
                interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
            )
            .onSizeChanged { size ->
                screenSize = size
                game.setScreenSize(size)
            }
    ) {
        // Game canvas
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Draw clouds
            drawClouds()

            // Draw pipes
            game.pipes.forEach { pipe ->
                drawPipe(pipe, size.height.toInt())
            }

            // Draw bird
            drawBird(game.bird, game.gameState)

            // Draw ground
            drawGround(size)
        }

        // Score display
        if (game.gameState == GameState.PLAYING || game.gameState == GameState.GAME_OVER) {
            Text(
                text = "${game.score}",
                fontSize = 64.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 80.dp)
                    .shadow(8.dp)
            )
        }

        // Start screen
        if (game.gameState == GameState.READY) {
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = " Flappy Bird",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .shadow(8.dp)
                        .padding(bottom = 24.dp)
                )

                Button(
                    onClick = { game.start() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFA500)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .padding(8.dp)
                        .shadow(8.dp, RoundedCornerShape(16.dp))
                ) {
                    Text(
                        text = "START GAME",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                    )
                }

                Text(
                    text = "Tap to flap!",
                    fontSize = 18.sp,
                    color = Color.White.copy(alpha = 0.8f),
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }

        // Game over screen
        if (game.gameState == GameState.GAME_OVER) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
            )

            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(40.dp)
                    .shadow(16.dp, RoundedCornerShape(24.dp)),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Game Over!",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE74C3C)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Score: ${game.score}",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2C3E50)
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { game.start() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF27AE60)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.shadow(8.dp, RoundedCornerShape(16.dp))
                ) {
                    Text(
                        text = "PLAY AGAIN",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawClouds() {
    // Simple cloud decorations
    val cloudColor = Color.White.copy(alpha = 0.6f)

    // Cloud 1
    drawCircle(
        color = cloudColor,
        radius = 40f,
        center = Offset(150f, 100f)
    )
    drawCircle(
        color = cloudColor,
        radius = 50f,
        center = Offset(200f, 100f)
    )
    drawCircle(
        color = cloudColor,
        radius = 40f,
        center = Offset(250f, 100f)
    )

    // Cloud 2
    drawCircle(
        color = cloudColor,
        radius = 35f,
        center = Offset(600f, 200f)
    )
    drawCircle(
        color = cloudColor,
        radius = 45f,
        center = Offset(650f, 200f)
    )
    drawCircle(
        color = cloudColor,
        radius = 35f,
        center = Offset(700f, 200f)
    )
}

private fun DrawScope.drawBird(bird: Bird, gameState: GameState) {
    // Calculate rotation based on velocity
    val rotation = (bird.velocity * 3).coerceIn(-30f, 60f)

    // Bird body
    drawCircle(
        color = Color(0xFFFFD700), // Gold color
        radius = 20f,
        center = bird.position
    )

    // Bird wing
    val wingOffset = if (gameState == GameState.PLAYING) {
        if ((System.currentTimeMillis() / 100) % 2 == 0L) -5f else 5f
    } else {
        0f
    }

    drawCircle(
        color = Color(0xFFFFA500), // Orange
        radius = 12f,
        center = Offset(bird.position.x - 8f, bird.position.y + wingOffset)
    )

    // Bird eye
    drawCircle(
        color = Color.White,
        radius = 6f,
        center = Offset(bird.position.x + 8f, bird.position.y - 5f)
    )
    drawCircle(
        color = Color.Black,
        radius = 3f,
        center = Offset(bird.position.x + 10f, bird.position.y - 5f)
    )

    // Bird beak
    val beakPath = Path().apply {
        moveTo(bird.position.x + 15f, bird.position.y)
        lineTo(bird.position.x + 25f, bird.position.y)
        lineTo(bird.position.x + 15f, bird.position.y + 5f)
        close()
    }
    drawPath(
        path = beakPath,
        color = Color(0xFFFF6347) // Tomato red
    )
}

private fun DrawScope.drawPipe(pipe: Pipe, screenHeight: Int) {
    val pipeColor = Color(0xFF228B22) // Forest green
    val pipeHighlight = Color(0xFF32CD32) // Lime green
    val pipeWidth = 80f

    // Top pipe
    drawRect(
        color = pipeColor,
        topLeft = Offset(pipe.x, 0f),
        size = Size(pipeWidth, pipe.gapY)
    )
    // Top pipe highlight
    drawRect(
        color = pipeHighlight,
        topLeft = Offset(pipe.x, 0f),
        size = Size(10f, pipe.gapY)
    )
    // Top pipe cap
    drawRect(
        color = pipeColor,
        topLeft = Offset(pipe.x - 10f, pipe.gapY - 30f),
        size = Size(pipeWidth + 20f, 30f)
    )

    // Bottom pipe
    val bottomPipeTop = pipe.gapY + pipe.gapHeight
    drawRect(
        color = pipeColor,
        topLeft = Offset(pipe.x, bottomPipeTop),
        size = Size(pipeWidth, screenHeight - bottomPipeTop)
    )
    // Bottom pipe highlight
    drawRect(
        color = pipeHighlight,
        topLeft = Offset(pipe.x, bottomPipeTop),
        size = Size(10f, screenHeight - bottomPipeTop)
    )
    // Bottom pipe cap
    drawRect(
        color = pipeColor,
        topLeft = Offset(pipe.x - 10f, bottomPipeTop),
        size = Size(pipeWidth + 20f, 30f)
    )
}

private fun DrawScope.drawGround(canvasSize: Size) {
    val groundHeight = 80f
    val groundTop = canvasSize.height - groundHeight

    // Ground
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF8B4513), // Saddle brown
                Color(0xFF654321)  // Dark brown
            ),
            startY = groundTop,
            endY = canvasSize.height
        ),
        topLeft = Offset(0f, groundTop),
        size = Size(canvasSize.width, groundHeight)
    )

    // Grass on top of ground
    drawRect(
        color = Color(0xFF228B22),
        topLeft = Offset(0f, groundTop),
        size = Size(canvasSize.width, 10f)
    )
}
