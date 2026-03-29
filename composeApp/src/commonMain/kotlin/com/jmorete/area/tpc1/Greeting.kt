package com.jmorete.area.tpc1

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        val name = "João"
        return "Hi! my name is $name!"
    }
}