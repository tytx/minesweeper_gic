package minesweeper.domain

/**
 * Represents the result of revealing a cell.
 */
sealed class RevealResult {
    /**
     * Cell was successfully revealed.
     *
     */
    data class Success(val adjacentMines: Int, val cellsRevealed: Int) : RevealResult()

    /**
     * Cell contained a mine - game over.
     */
    data object Mine : RevealResult()

    /**
     * Cell was already revealed.
     */
    data object AlreadyRevealed : RevealResult()

    /**
     * Invalid position.
     */
    data object InvalidPosition : RevealResult()
}
