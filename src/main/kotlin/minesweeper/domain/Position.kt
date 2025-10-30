package minesweeper.domain

/**
 * Represents a position on the grid using row and column indices.
 *
 * @property row The row index (0-based)
 * @property col The column index (0-based)
 */
data class Position(val row: Int, val col: Int) {
    /**
     * Returns all adjacent positions (including diagonals).
     */
    fun getAdjacentPositions(): List<Position> = listOf(
        Position(row - 1, col - 1), Position(row - 1, col), Position(row - 1, col + 1),
        Position(row, col - 1),                             Position(row, col + 1),
        Position(row + 1, col - 1), Position(row + 1, col), Position(row + 1, col + 1)
    )

    companion object {
        /**
         * Parses a position from user input (e.g., "A1", "B3").
         * @return Position or null if invalid format
         */
        fun fromInput(input: String): Position? {
            if (input.length < 2) return null

            val row = input[0].uppercaseChar() - 'A'
            val col = input.substring(1).toIntOrNull()?.minus(1) ?: return null

            return Position(row, col)
        }
    }

    /**
     * Converts position to user-friendly format (e.g., "A1").
     */
    fun toDisplayString(): String = "${('A' + row)}${col + 1}"
}
