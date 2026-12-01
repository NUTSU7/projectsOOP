package org.liviu.sink

import java.io.File

class FileSink(private val file: File) : Sink {
    var intialized = false
    override fun write(message: String) {
        if(!intialized) {
            file.writeText("")
            intialized = true
        }
        file.appendText("$message\n")
    }
}