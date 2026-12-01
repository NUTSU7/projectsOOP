package org.liviu.sink

import java.io.File

class FileSink(val file: File) : Sink {
    var intialized = false
    override fun write(message: String) {
        val file = File("/Users/liviu/UTM/OOP/logs/logs.txt")
        if(!intialized) {
            file.writeText("")
            intialized = true
        }
        file.appendText("$message\n")
    }
}