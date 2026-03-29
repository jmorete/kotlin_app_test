package com.jmorete.area.tpc1

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform