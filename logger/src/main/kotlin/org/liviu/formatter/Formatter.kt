package org.liviu.formatter
import org.liviu.logger.LogLevel
import java.time.format.DateTimeFormatter

interface Formatter {
    companion object {
        var TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss")
        val RANDOM_MESSAGES = mapOf(
            LogLevel.TRACE to listOf(
                "Entering method",
                "Step completed",
                "Checking internal state"
            ),
            LogLevel.INFO to listOf(
                "Operation completed",
                "Everything looks good",
                "Here is your result"
            ),
            LogLevel.WARN to listOf(
                "Something unexpected happened",
                "Continuing anyway",
                "Value looks unusual"
            ),
            LogLevel.ERROR to listOf(
                "Operation failed",
                "Invalid input",
                "Something went wrong"
            )
        )
    }
    
    public fun formatMessage(name: String, logLevel: org.liviu.logger.LogLevel, message: String, args: Array<out Any>): String
    fun fillArgs(message: String, args: Array<out Any>): String{
        val sb = StringBuilder()
        var next = 0
        var i = 0
        while (i < message.length) {
            val c = message[i]
            when {
                c == '%' && i + 1 < message.length && message[i + 1] == '%' -> {
                    sb.append('%'); i += 2; continue
                }

                c == '%' && next < args.size -> sb.append(args[next++])
                else -> sb.append(c)
            }
            i++
        }
        while (next < args.size) sb.append(' ').append(args[next++])   // leftover args
        return sb.toString()
    }
}