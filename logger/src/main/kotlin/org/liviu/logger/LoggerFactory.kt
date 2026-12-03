package org.liviu.logger

import org.liviu.config.*
import org.liviu.sink.*
import org.liviu.formatter.*
import java.io.File
import kotlinx.serialization.json.*

class LoggerFactory(private val config: Config) {
    private val formatter: Formatter
    private val sink: Sink
    private val closeables = mutableListOf<AutoCloseable>()

    init {
        val levelName = config.getOr("log.level", "INFO")
        val level = LogLevel.entries.find { it.name == levelName.uppercase() }
            ?: throw ConfigException("Invalid log.level: $levelName")
        Logger.setLevel(level)

        formatter = when (config.getOr("log.format", "pattern")) {
            "pattern" -> PatternFormatter(config.getOr("log.pattern", "[%t] [%l] %n: %m"))
            "json" -> JsonFormatter()
            else -> throw ConfigException("Invalid log.format")
        }

        val sinkNames = config.getOr("log.sinks", "console").split(",").map { it.trim() }
        sink = MultiSink(sinkNames.map { name ->
            when (name) {
                "console" -> ConsoleSink()
                "file" -> AsyncSink(
                    FileSink(
                        File(
                            config["log.file"]
                                ?: throw ConfigException("log.sinks has 'file' but log.file is missing")
                        )
                    )
                ).also { closeables += it }

                else -> throw ConfigException("Unknown sink: $name")
            }
        })
    }

    fun create(name: String): Logger = Logger(name, formatter, sink)

    fun close() = closeables.forEach { it.close() }
}