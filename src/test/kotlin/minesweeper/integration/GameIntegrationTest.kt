package minesweeper.integration

import minesweeper.domain.Game
import minesweeper.domain.GameState
import minesweeper.domain.Position
import minesweeper.domain.RevealResult
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Integration tests that verify the entire game flow. 4x4 mine
 */
class GameIntegrationTest {
    @Test
    fun `should complete full winning game scenario`() {
        val game = Game.createWithMines(4, listOf(
            Position(0, 1), // A2
            Position(1, 1), // B2
            Position(2, 0)  // C1
        ))

        val (game2, result1) = game.reveal(Position(3, 3))
        assertTrue(result1 is RevealResult.Success)
        assertEquals(0, result1.adjacentMines)
        assertTrue(result1.cellsRevealed > 1)

        val (game3, result2) = game2.reveal(Position(1, 0))
        assertTrue(result2 is RevealResult.Success)
        assertEquals(3, result2.adjacentMines)

        val (game4, result3) = game3.reveal(Position(0, 0))
        assertTrue(result3 is RevealResult.Success)
        assertEquals(2, result3.adjacentMines)

        val (game5, result4) = game4.reveal(Position(3, 0))
        assertTrue(result4 is RevealResult.Success)
        assertEquals(1, result4.adjacentMines)

        assertTrue(game5.state is GameState.Won)
    }
}
