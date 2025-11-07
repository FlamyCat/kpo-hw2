package com.flamycat.kpohw2.serialization.services

import com.flamycat.kpohw2.commands.TimedCommand
import com.flamycat.kpohw2.serialization.JsonSerializationPaths
import com.flamycat.kpohw2.serialization.YamlSerializationPaths
import com.flamycat.kpohw2.serialization.services.json.JsonDeserializationService
import com.flamycat.kpohw2.ui.MainPageSubmenu
import com.flamycat.kpohw2.ui.OptionsPromptService
import org.springframework.stereotype.Service
import java.io.IOException

@Service
class ImportService(
    private val deserializationServices: List<DeserializationService>,
    private val optionsPromptService: OptionsPromptService
) {
    fun execute() {
        val selectedFormat =
            TimedCommand(
                optionsPromptService.promptOptions(
                    options = deserializationServices,
                    prompt = "Выберите формат данных:"
                )!!
            )

        val paths = if (selectedFormat.innerCommand is JsonDeserializationService) {
            JsonSerializationPaths
        } else {
            YamlSerializationPaths
        }

        try {
            selectedFormat.execute(paths)
        } catch (e: IOException) {
            println("Не удалось выполнить импорт: $e")
        }
    }

    @Service
    class ExecuteCommand(
        private val importService: ImportService
    ): MainPageSubmenu {
        override fun execute(args: Unit) {
            importService.execute()
        }

        override val title = "Импортировать данные"
    }
}
