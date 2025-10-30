package minesweeper.domain

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class GameTest {
    @Test
    fun `should lose when revealing mine`() {
        val game = Game.createWithMines(3, listOf(Position(1, 1)))
        val (newGame, result) = game.reveal(Position(1, 1))

        assertTrue(result is RevealResult.Mine)
        assertTrue(newGame.state is GameState.Lost)
        assertTrue(newGame.isGameOver())
    }

    @Test
    fun `should return invalid position for out of bounds`() {
        val game = Game.create(3, 1)
        val (_, result) = game.reveal(Position(5, 5))

        assertTrue(result is RevealResult.InvalidPosition)
    }

    @Test
    fun `should cascade reveal when cell has no adjacent mines`() {
        // Create 3x3 grid with mine at (0, 0)
        // When revealing (2, 2), should cascade reveal multiple cells
        val game = Game.createWithMines(3, listOf(Position(0, 0)))
        val (newGame, result) = game.reveal(Position(2, 2))

        assertTrue(result is RevealResult.Success)
        val successResult = result as RevealResult.Success
        assertTrue(successResult.cellsRevealed > 1, "Should reveal multiple cells")

        // Check that cells were cascaded
        assertTrue(newGame.grid.getCell(Position(2, 2))?.isRevealed == true)
        assertTrue(newGame.grid.getCell(Position(2, 1))?.isRevealed == true)
        assertTrue(newGame.grid.getCell(Position(1, 2))?.isRevealed == true)
    }

    @Test
    fun `should win when all non-mine cells are revealed`() {
        // 2x2 grid with 1 mine, need to reveal 3 cells to win
        val game = Game.createWithMines(2, listOf(Position(0, 0)))

        val (game2, _) = game.reveal(Position(0, 1))
        assertFalse(game2.isGameOver())

        val (game3, _) = game2.reveal(Position(1, 0))
        assertFalse(game3.isGameOver())

        val (game4, _) = game3.reveal(Position(1, 1))
        assertTrue(game4.state is GameState.Won)
        assertTrue(game4.isGameOver())
    }

    @Test
    fun `should not allow moves after game is over`() {
        val game = Game.createWithMines(3, listOf(Position(1, 1)))
        val (lostGame, _) = game.reveal(Position(1, 1))

        assertTrue(lostGame.isGameOver())

        // Try to reveal another cell
        val (_, result) = lostGame.reveal(Position(0, 0))
        assertTrue(result is RevealResult.InvalidPosition)
    }
}
