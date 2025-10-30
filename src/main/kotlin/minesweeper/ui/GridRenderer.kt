package minesweeper.ui

import minesweeper.domain.Grid
import minesweeper.domain.Position

/**
 * Responsible for rendering the grid to a string format.
 */
class GridRenderer {
    fun render(grid: Grid): String {
        val builder = StringBuilder()

        // Header row with column numbers
        builder.append("  ")
        for (col in 0 until grid.size) {
            builder.append("${col + 1} ")
        }
        builder.appendLine()

        // Each row with row letter and cell contents
        for (row in 0 until grid.size) {
            val rowLetter = 'A' + row
            builder.append("$rowLetter ")

            for (col in 0 until grid.size) {
                val cell = grid.getCell(Position(row, col))
                builder.append("${cell?.displayChar() ?: "?"} ")
            }
            builder.appendLine()
        }

        return builder.toString()
    }
}
