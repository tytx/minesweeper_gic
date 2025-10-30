package minesweeper.domain

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class PositionTest {
    @Test
    fun `should parse valid position from input`() {
        val position = Position.fromInput("A1")

        assertEquals(Position(0, 0), position)
    }

    @Test
    fun `should return null for invalid format`() {
        assertNull(Position.fromInput(""))
        assertNull(Position.fromInput("A"))
        assertNull(Position.fromInput("1A"))
        assertNull(Position.fromInput("AA"))
    }
}
