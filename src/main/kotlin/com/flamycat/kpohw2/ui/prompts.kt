package com.flamycat.kpohw2.ui

import java.util.*

fun promptUuid(): UUID {
    print("Введите ID интересующего вас счета (в формате UUID): ")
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
