package org.example

import minesweeper.ui.GameController
import minesweeper.ui.StandardConsoleIO

fun main() {
    val console = StandardConsoleIO.create()
    val controller = GameController(console)

    while (true) {
        controller.runGame()
    }
}