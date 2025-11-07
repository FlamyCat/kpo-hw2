package com.flamycat.kpohw2.serialization.services

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.commands.TimedCommand
import com.flamycat.kpohw2.serialization.JsonSerializationPaths
import com.flamycat.kpohw2.serialization.SerializationPaths
import com.flamycat.kpohw2.serialization.YamlSerializationPaths
import com.flamycat.kpohw2.serialization.services.json.JsonSerializationService
import com.flamycat.kpohw2.ui.MainPageSubmenu
import com.flamycat.kpohw2.ui.OptionsPromptService
import org.springframework.stereotype.Service
import java.io.IOException

@Service
class ExportService(
    private val submenus: List<Submenu>, private val optionsPromptService: OptionsPromptService
) {
    fun export() {
        val selectedFormat = TimedCommand(
            optionsPromptService.promptOptions(
                options = submenus, prompt = "Выберите формат данных:"
            )!!
        )

        val paths = if (selectedFormat.innerCommand is JsonSerializationService.ExecuteCommand) {
            JsonSerializationPaths
        } else {
            YamlSerializationPaths
        }

        try {
            selectedFormat.execute(paths)
        } catch (e: IOException) {
            println("Не удалось выполнить экспорт данных: $e")
            return
        }

        println(
            buildString {
                appendLine("Данные были успешно сохранены по следующим путям:")
                appendLine(paths.format())
            }
        )
    }

    interface Submenu: Command<Unit, SerializationPaths>

    @Service
    class ExecuteCommand(
        private val exportService: ExportService
    ): MainPageSubmenu {
        override fun execute(args: Unit) {
            exportService.export()
        }

        override val title = "Экспортировать данные"
    }
}
