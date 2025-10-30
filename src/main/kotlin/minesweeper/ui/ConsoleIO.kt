package minesweeper.ui

import java.io.BufferedReader
import java.io.PrintWriter

interface ConsoleIO {
    fun readLine(): String?
    fun println(message: String = "")
    fun print(message: String)
}

class StandardConsoleIO(
    private val reader: BufferedReader,
    private val writer: PrintWriter
) : ConsoleIO {
    override fun readLine(): String? = reader.readLine()

    override fun println(message: String) {
        writer.println(message)
        writer.flush()
    }

    override fun print(message: String) {
        writer.print(message)
        writer.flush()
    }

    companion object {
        fun create(): StandardConsoleIO {
            val reader = System.`in`.bufferedReader()
            val writer = PrintWriter(System.out, true)
            return StandardConsoleIO(reader, writer)
        }
    }
}
