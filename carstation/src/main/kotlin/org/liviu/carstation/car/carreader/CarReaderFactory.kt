package org.liviu.carstation.car.carreader

import org.liviu.config.Config
import org.liviu.config.ConfigException
import java.io.File

fun carReaderFrom(config: Config): CarReader {
    val input = config["input"] ?: throw ConfigException("missing input")
    val file = File(input)
    return when (file.extension) {
        "txt"  -> LinesCarReader(file)
        "json" -> JsonCarReader(file)
        else   -> throw ConfigException("unsupported input: $input")
    }
}