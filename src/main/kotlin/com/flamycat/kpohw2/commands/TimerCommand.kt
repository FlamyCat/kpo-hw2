package com.flamycat.kpohw2.commands

import org.springframework.stereotype.Service
import kotlin.time.Duration
import kotlin.time.measureTime

@Service
class TimedCommand<out T, in Args, InnerCommand: Command<T, Args>>(
    private val innerCommand: InnerCommand
) : Command<TimedCommand.Output<T>, Args> {
    data class Output<out T>(
        val output: T,
        val elapsed: Duration
    )

    override fun execute(args: Args): Output<T> {
        var commandOutput: T
        val elapsed = measureTime { 
            commandOutput = innerCommand.execute(args)
        }
        
        return Output(
            output = commandOutput,
            elapsed = elapsed
        )
    }

    override val title: String
        get() = innerCommand.title
}
