package com.jmorete.area.tpc1

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "tpc1",
    ) {
        App()
    }
}