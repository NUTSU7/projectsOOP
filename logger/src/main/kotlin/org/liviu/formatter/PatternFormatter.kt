package org.liviu.formatter

import org.liviu.logger.LogLevel
import java.time.LocalTime

class PatternFormatter(format: String) : Formatter {
    companion object {
        var format = "[%t] [%l] %n: %m, %r"
    }
    
    init {
        Companion.format = format
    }
    
    constructor() : this(Companion.format) {
    }
    
    override fun formatMessage(name: String, logLevel: LogLevel, message: String, args: Array<out Any>): String{
        val time = LocalTime.now().format(Formatter.TIME_FORMAT)
        val randomMessage = Formatter.RANDOM_MESSAGES.getValue(logLevel).random()
        
        val msg = if (args != null) fillArgs(message, args) else message
        
        return format.replace("%t", time)
            .replace("%l", logLevel.name)
            .replace("%n", name)
            .replace("%m", msg)
            .replace("%r", randomMessage)
    }

}