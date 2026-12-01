package org.liviu.queue

class QueueFullException(message: String) : RuntimeException(message)
class QueueEmptyException(message: String) : RuntimeException(message)