package com.flamycat.kpohw2.ui

interface IoSource {
    fun print(output: String)
    fun println(output: String = "")

    fun readLine(): String?
}