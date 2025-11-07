package com.flamycat.kpohw2.ui

import org.springframework.stereotype.Service
import java.util.UUID

class UuidOption(val uuid: UUID): Option {
    override val title: String
        get() = uuid.toString()
}

@Service
class UuidOptionsPromptService(
    private val optionsPromptService: OptionsPromptService
) {
    fun promptOptions(options: List<UUID>, prompt: String = "", emptyListMessage: String = ""): UUID? {
        if (options.isEmpty()) {
            println(emptyListMessage)
            return null
        }
        
        val selected = optionsPromptService.promptOptions(
            options = options.map(::UuidOption),
            prompt = prompt
        )

        return selected?.uuid
    }
}