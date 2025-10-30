package minesweeper.domain

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CellTest {
    @Test
    fun `revealed cell should display adjacent mine count`() {
        val cell = Cell(isRevealed = true, adjacentMines = 3)

        assertEquals("3", cell.displayChar())
    }
}
