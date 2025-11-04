package com.flamycat.kpohw2.commands

interface Command<out T, in Args> {
    fun execute(args: Args): T
}