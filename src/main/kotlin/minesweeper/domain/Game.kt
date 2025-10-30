package minesweeper.domain

/**
 * Represents a Minesweeper game with all game logic.
 *
 * @property grid The game grid
 * @property state The current game state
 */
class Game private constructor(
    val grid: Grid,
    val state: GameState = GameState.InProgress
) {
    /**
     * Reveals a cell at the specified position.
     * Automatically reveals adjacent cells if the cell has no adjacent mines.
     *
     * @return Pair of updated Game and RevealResult
     */
    fun reveal(position: Position): Pair<Game, RevealResult> {
        if (state != GameState.InProgress) {
            return this to RevealResult.InvalidPosition
        }

        val cell = grid.getCell(position) ?: return this to RevealResult.InvalidPosition

        if (cell.isRevealed) {
            return this to RevealResult.AlreadyRevealed
        }

        if (cell.hasMine) {
            val newState = GameState.Lost(position)
            return Game(grid, newState) to RevealResult.Mine
        }

        // Reveal the cell and potentially cascade
        val (newGrid, revealedCount) = revealCellAndCascade(grid, position)
        val newGame = Game(newGrid, checkWinCondition(newGrid))

        return newGame to RevealResult.Success(cell.adjacentMines, revealedCount)
    }

    /**
     * Reveals a cell and cascades to adjacent cells if no adjacent mines.
     */
    private fun revealCellAndCascade(
        currentGrid: Grid,
        position: Position
    ): Pair<Grid, Int> {
        val cell = currentGrid.getCell(position) ?: return currentGrid to 0

        if (cell.isRevealed || cell.hasMine) {
            return currentGrid to 0
        }

        // Reveal current cell
        var newGrid = currentGrid.updateCell(position, cell.reveal())
        var totalRevealed = 1

        // If no adjacent mines, cascade to adjacent cells
        if (cell.adjacentMines == 0) {
            val adjacentPositions = newGrid.getValidAdjacentPositions(position)
            adjacentPositions.forEach { adjPos ->
                val (updatedGrid, count) = revealCellAndCascade(newGrid, adjPos)
                newGrid = updatedGrid
                totalRevealed += count
            }
        }

        return newGrid to totalRevealed
    }

    /**
     * Checks if the win condition is met (all non-mine cells revealed).
     */
    private fun checkWinCondition(currentGrid: Grid): GameState {
        val totalCells = currentGrid.size * currentGrid.size
        val mineCount = currentGrid.countMines()
        val revealedCount = currentGrid.countRevealedCells()

        return if (revealedCount == totalCells - mineCount) {
            GameState.Won
        } else {
            GameState.InProgress
        }
    }

    /**
     * Checks if the game is over (won or lost).
     */
    fun isGameOver(): Boolean = state != GameState.InProgress

    companion object {
        /**
         * Creates a new game with specified parameters.
         *
         * @param size Grid size
         * @param mineCount Number of mines
         * @return New Game instance
         */
        fun create(size: Int, mineCount: Int): Game {
            val grid = Grid.create(size, mineCount)
            return Game(grid)
        }

        /**
         * Creates a game with predefined mine positions (for testing).
         */
        fun createWithMines(size: Int, minePositions: List<Position>): Game {
            val grid = Grid.createWithMines(size, minePositions)
            return Game(grid)
        }

        /**
         * Calculates maximum allowed mines (35% of total cells).
         */
        fun calculateMaxMines(size: Int): Int {
            val totalCells = size * size
            return (totalCells * 0.35).toInt()
        }
    }
}
