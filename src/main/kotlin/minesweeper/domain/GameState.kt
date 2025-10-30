package minesweeper.domain

/**
 * Represents the possible states of a Minesweeper game.
 */
sealed class GameState {
    /**
     * Game is still in progress.
     */
    data object InProgress : GameState()

    /**
     * Game has been won (all non-mine cells revealed).
     */
    data object Won : GameState()

    /**
     * Game has been lost (mine revealed).
     */
    data class Lost(val minePosition: Position) : GameState()
}
