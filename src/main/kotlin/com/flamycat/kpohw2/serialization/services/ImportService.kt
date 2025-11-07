package com.flamycat.kpohw2.serialization.services

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.commands.TimedCommand
import com.flamycat.kpohw2.serialization.JsonSerializationPaths
import com.flamycat.kpohw2.serialization.SerializationPaths
import com.flamycat.kpohw2.serialization.YamlSerializationPaths
import com.flamycat.kpohw2.serialization.services.json.JsonDeserializationService
import com.flamycat.kpohw2.ui.MainPageSubmenu
import com.flamycat.kpohw2.ui.OptionsPromptService
import org.springframework.stereotype.Service
import java.io.IOException

@Service
class ImportService(
    private val submenus: List<Submenu>,
    private val optionsPromptService: OptionsPromptService
) {
    fun execute() {
        val selectedFormat =
            TimedCommand(
                optionsPromptService.promptOptions(
                    options = submenus,
                    prompt = "Выберите формат данных:"
                )!!
            )

        val paths = if (selectedFormat.innerCommand is JsonDeserializationService.ExecuteCommand) {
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

    interface Submenu: Command<Unit, SerializationPaths>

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
