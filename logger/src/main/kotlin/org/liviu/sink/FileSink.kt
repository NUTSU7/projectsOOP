package org.liviu.sink

import java.io.File

class FileSink : Sink {
    override fun write(message: String) {
        val file = File("/Users/liviu/UTM/OOP/logs/logs.txt")
        file.appendText("$message\n")
    }
}