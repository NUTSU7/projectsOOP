package org.liviu.queue

interface Queue<T> {
    fun enqueue(item: T)
    fun dequeue(): T
    fun size(): Int
    fun isEmpty(): Boolean
    fun isFull(): Boolean = false
}