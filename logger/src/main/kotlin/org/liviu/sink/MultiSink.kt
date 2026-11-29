package org.liviu.sink

class MultiSink(private val sinks: List<Sink>) : Sink {

    override fun write(message: String) {
        for (sink in sinks) {
            sink.write(message)
        }
    }
    
}