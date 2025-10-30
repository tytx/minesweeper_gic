package minesweeper.ui

import minesweeper.domain.*

/**
 * Controls the game flow and user interactions.
 */
class GameController(
    private val console: ConsoleIO,
    private val renderer: GridRenderer = GridRenderer()
) {
    /**
     * Starts and runs a complete game session.
     */
    fun runGame() {
        console.println("Welcome to GIC Minesweeper (sample game)!")
        console.println()

        val (size, mineCount) = getGameParameters() ?: return

        var game = Game.create(size, mineCount)

        console.println()
        console.println("Here is your minefield:")
        console.println(renderer.render(game.grid))

        // Main game loop
        while (!game.isGameOver()) {
            val position = getPlayerMove() ?: continue

            val (newGame, result) = game.reveal(position)
            game = newGame

            handleRevealResult(result)

            console.println()
            console.println("Here is your updated minefield:")
            console.println(renderer.render(game.grid))
        }

        // Handle end game
        handleGameEnd(game.state)
    }

    /**
     * Prompts user for grid size and mine count.
     */
    private fun getGameParameters(): Pair<Int, Int>? {
        val size = promptForInt(
            "Enter the size of the grid (e.g. 4 for a 4x4 grid): ",
            min = 2,
            max = 26
        ) ?: return null

        val maxMines = Game.calculateMaxMines(size)
        val mineCount = promptForInt(
            "Enter the number of mines to place on the grid (maximum is ~35% of the total squares): ",
            min = 1,
            max = maxMines
        ) ?: return null

        return size to mineCount
    }

    /**
     * Prompts for an integer within specified range.
     */
    private fun promptForInt(prompt: String, min: Int, max: Int): Int? {
        while (true) {
            console.print(prompt)
            val input = console.readLine()?.trim() ?: return null

            val value = input.toIntOrNull()
            if (value == null) {
                console.println("Please enter a valid number.")
                continue
            }

            if (value < min || value > max) {
                console.println("Please enter a number between $min and $max.")
                continue
            }

            return value
        }
    }

    /**
     * Prompts player for their move.
     */
    private fun getPlayerMove(): Position? {
        console.print("Select a square to reveal (e.g. A1): ")
        val input = console.readLine()?.trim() ?: return null

        val position = Position.fromInput(input)
        if (position == null) {
            console.println("Invalid input. Please use format like A1, B2, etc.")
        }

        return position
    }

    /**
     * Displays appropriate message based on reveal result.
     */
    private fun handleRevealResult(result: RevealResult) {
        when (result) {
            is RevealResult.Success -> {
                val mineWord = if (result.adjacentMines == 1) "mine" else "mines"
                console.println("This square contains ${result.adjacentMines} adjacent $mineWord.")
            }
            is RevealResult.AlreadyRevealed -> {
                console.println("This cell has already been revealed.")
            }
            is RevealResult.InvalidPosition -> {
                console.println("Invalid position. Please try again.")
            }

            RevealResult.Mine -> {
                console.println("Oh no, you detonated a mine!")
            }
        }
    }

    /**
     * Displays end game message.
     */
    private fun handleGameEnd(state: GameState) {
        when (state) {
            is GameState.Won -> {
                console.println("Congratulations, you have won the game!")
            }
            is GameState.Lost -> {
                console.println("Oh no, you detonated a mine! Game over.")
            }

            GameState.InProgress -> {
                // This should never happen as handleGameEnd is only called when game is over
                console.println("Game ended unexpectedly.")
            }
        }

        console.println("Press any key to play again...")
        console.readLine()
    }
}
