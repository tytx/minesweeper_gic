package minesweeper.domain

import org.junit.jupiter.api.Test
import kotlin.random.Random
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class GridTest {
    @Test
    fun `should place correct number of mines`() {
        val grid = Grid.create(4, 3)

        assertEquals(3, grid.countMines())
    }

    @Test
    fun `should calculate adjacent mines correctly`() {
        // Grid with mine at (1,1):
        val grid = Grid.createWithMines(3, listOf(Position(1, 1)))

        assertEquals(1, grid.getCell(Position(0, 0))?.adjacentMines)
        assertEquals(1, grid.getCell(Position(0, 1))?.adjacentMines)
        assertEquals(1, grid.getCell(Position(0, 2))?.adjacentMines)
        assertEquals(1, grid.getCell(Position(1, 0))?.adjacentMines)
        assertEquals(1, grid.getCell(Position(1, 2))?.adjacentMines)
        assertEquals(1, grid.getCell(Position(2, 0))?.adjacentMines)
        assertEquals(1, grid.getCell(Position(2, 1))?.adjacentMines)
        assertEquals(1, grid.getCell(Position(2, 2))?.adjacentMines)
    }
}
