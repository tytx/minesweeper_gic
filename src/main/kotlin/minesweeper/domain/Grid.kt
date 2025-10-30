package minesweeper.domain

import kotlin.random.Random

/**
 * Represents the Minesweeper grid with all cells and mine placement logic.
 */
class Grid private constructor(
    val size: Int,
    private val cells: Array<Array<Cell>>
) {

    fun getCell(position: Position): Cell? {
        if (!isValidPosition(position)) return null
        return cells[position.row][position.col]
    }

    /**
     * Updates the cell at the specified position.
     */
    fun updateCell(position: Position, cell: Cell): Grid {
        if (!isValidPosition(position)) return this

        val newCells = cells.map { it.clone() }.toTypedArray()
        newCells[position.row][position.col] = cell
        return Grid(size, newCells)
    }

    /**
     * Checks if a position is within our grid bounds.
     */
    private fun isValidPosition(position: Position): Boolean =
        position.row in 0 until size && position.col in 0 until size

    /**
     * Gets all valid adjacent positions for a given position.
     */
    fun getValidAdjacentPositions(position: Position): List<Position> =
        position.getAdjacentPositions().filter { isValidPosition(it) }

    /**
     * Counts mines in adjacent cells.
     */
    private fun countAdjacentMines(position: Position): Int =
        getValidAdjacentPositions(position).count { pos ->
            getCell(pos)?.hasMine == true
        }


    private fun getAllPositions(): List<Position> =
        (0 until size).flatMap { row ->
            (0 until size).map { col ->
                Position(row, col)
            }
        }

    fun countRevealedCells(): Int =
        getAllPositions().count { getCell(it)?.isRevealed == true }

    fun countMines(): Int =
        getAllPositions().count { getCell(it)?.hasMine == true }

    companion object {
        fun create(size: Int, mineCount: Int, random: Random = Random.Default): Grid {
            require(size > 0) { "Grid size must be positive" }
            require(mineCount >= 0) { "Mine count cannot be negative" }
            require(mineCount < size * size) { "Mine count must be less than total cells" }

            // Initialize empty grid
            val cells = Array(size) { Array(size) { Cell() } }

            // Place mines randomly
            val positions = (0 until size).flatMap { row ->
                (0 until size).map { col -> Position(row, col) }
            }.shuffled(random).take(mineCount)

            positions.forEach { pos ->
                cells[pos.row][pos.col] = Cell(hasMine = true)
            }

            // Calculate adjacent mine counts
            val grid = Grid(size, cells)
            return grid.calculateAdjacentMines()
        }

        /**
         * Creates a grid with mines at specific positions
         */
        fun createWithMines(size: Int, minePositions: List<Position>): Grid {
            val cells = Array(size) { Array(size) { Cell() } }

            minePositions.forEach { pos ->
                if (pos.row in 0 until size && pos.col in 0 until size) {
                    cells[pos.row][pos.col] = Cell(hasMine = true)
                }
            }

            val grid = Grid(size, cells)
            return grid.calculateAdjacentMines()
        }
    }

    /**
     * Recalculates adjacent mine counts for all cells.
     */
    private fun calculateAdjacentMines(): Grid {
        var newGrid = this
        getAllPositions().forEach { pos ->
            val cell = getCell(pos)
            if (cell != null && !cell.hasMine) {
                val count = countAdjacentMines(pos)
                newGrid = newGrid.updateCell(pos, cell.withAdjacentMines(count))
            }
        }
        return newGrid
    }
}
