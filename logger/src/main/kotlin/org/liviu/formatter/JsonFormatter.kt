package org.liviu.formatter
import org.liviu.logger.LogLevel
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
data class StructuredLog(
    val time: String,
    val level: String,
    val logger: String,
    val message: String,
    val randomMessage: String
)

class JsonFormatter : Formatter {
    override fun formatMessage(name: String, logLevel: LogLevel, message: String, args: Array<out Any>): String {
        val msg = if (args != null) fillArgs(message, args) else message
        val time = java.time.LocalTime.now().toString()
        val cleanMessage = message.replace("\n", " ")
        
        return Json.encodeToString(
            StructuredLog(
                time = time,
                level = logLevel.name,
                logger = name,
                message = cleanMessage,
                randomMessage = Formatter.RANDOM_MESSAGES.getValue(logLevel).random()
            )
        )
        
    }
}