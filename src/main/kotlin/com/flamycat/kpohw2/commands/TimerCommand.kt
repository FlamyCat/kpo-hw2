package com.flamycat.kpohw2.commands

import org.springframework.stereotype.Service
import kotlin.time.Duration
import kotlin.time.measureTime

@Service
class TimedCommand<out T, InnerCommand: Command<T>>(
    private val innerCommand: InnerCommand
) : Command<TimedCommand.Output<T>> {
    data class Output<out T>(
        val output: T,
        val elapsed: Duration
    )

    override fun execute(): Output<T> {
        var commandOutput: T
        val elapsed = measureTime { 
            commandOutput = innerCommand.execute()
        }
        
        return Output(
            output = commandOutput,
            elapsed = elapsed
        )
    }
}
