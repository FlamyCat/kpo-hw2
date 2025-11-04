package com.flamycat.kpohw2.ui

import com.flamycat.kpohw2.spring.PRODUCTION
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Component
@Profile(PRODUCTION)
class ConsoleIOSource : IOSource {
    override fun print(output: String) {
        kotlin.io.print(output)
    }

    override fun println(output: String) {
        kotlin.io.println(output)
    }

    override fun readlnOrNull() = kotlin.io.readlnOrNull()
    override fun readln() = kotlin.io.readln()
}
