package org.liviu.carstation.car

import java.io.File
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

class JsonCarReader(private val file: File) : CarReader {
    override fun readAll(): List<Car> {
        return Json.decodeFromString<List<Car>>(file.readText())
    }
}