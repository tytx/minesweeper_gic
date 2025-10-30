package minesweeper.domain

data class Cell(
    val hasMine: Boolean = false,
    val isRevealed: Boolean = false,
    val adjacentMines: Int = 0
) {
    /**
     * Creates a new cell with the revealed state changed.
     */
    fun reveal(): Cell = copy(isRevealed = true)

    /**
     * Creates a new cell with updated adjacent mine count.
     */
    fun withAdjacentMines(count: Int): Cell = copy(adjacentMines = count)

    /**
     * Returns the display character for this cell.
     */
    fun displayChar(): String = when {
        !isRevealed -> "_"
        hasMine -> "*"
        adjacentMines == 0 -> "0"
        else -> adjacentMines.toString()
    }
}
