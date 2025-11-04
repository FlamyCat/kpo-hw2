package com.flamycat.kpohw2.commands

import com.flamycat.kpohw2.ui.Option

interface Command<out T, in Args> : Option {
    fun execute(args: Args): T
}