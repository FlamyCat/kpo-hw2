package com.flamycat.kpohw2.ui

interface IOSource {
    fun print(output: String)
    fun println(output: String = "")

    fun readlnOrNull(): String?
    fun readln(): String
}