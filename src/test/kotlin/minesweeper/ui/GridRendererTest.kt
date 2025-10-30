package minesweeper.ui

import minesweeper.domain.Grid
import minesweeper.domain.Position
import org.junit.jupiter.api.Test
import kotlin.test.assertTrue

class GridRendererTest {
    private val renderer = GridRenderer()

    @Test
    fun `should render empty grid correctly`() {
        val grid = Grid.create(3, 0)
        val output = renderer.render(grid)

        assertTrue(output.contains("  1 2 3"))
        assertTrue(output.contains("A _ _ _"))
        assertTrue(output.contains("B _ _ _"))
        assertTrue(output.contains("C _ _ _"))
    }
}
