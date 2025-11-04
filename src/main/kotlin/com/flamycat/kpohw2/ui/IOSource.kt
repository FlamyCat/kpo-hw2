package com.flamycat.kpohw2.ui

interface IOSource {
    fun print(output: String)
    fun println(output: String = "")

    fun readLine(): String?
}