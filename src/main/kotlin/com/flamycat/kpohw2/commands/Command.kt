package com.flamycat.kpohw2.commands

interface Command<out T> {
    fun execute(): T
}