package com.flamycat.kpohw2.ui

import java.util.*

fun promptUuid(): UUID {
    while (true) {
        try {
            return readln().let {
                UUID.fromString(it)
            }
        } catch (_: IllegalArgumentException) {
            print("Введен невалидный UUID, попробуйте еще раз: ")
        }
    }
}
