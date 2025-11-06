package com.flamycat.kpohw2.serialization.services

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.commands.TimedCommand
import com.flamycat.kpohw2.serialization.JsonSerializationPaths
import com.flamycat.kpohw2.serialization.YamlSerializationPaths
import com.flamycat.kpohw2.serialization.services.json.JsonSerializationService
import com.flamycat.kpohw2.ui.OptionsPromptService
import org.springframework.stereotype.Service
import java.io.IOException

@Service
class ExportService(
    private val serializers: List<SerializationService>, private val optionsPromptService: OptionsPromptService
): Command<Unit, Unit> {
    override fun execute(args: Unit) {
        val selectedFormat = TimedCommand(
            optionsPromptService.promptOptions(
                options = serializers, prompt = "Выберите формат данных:"
            )!!
        )

        val paths = if (selectedFormat.innerCommand is JsonSerializationService) {
            JsonSerializationPaths
        } else {
            YamlSerializationPaths
        }

        try {
            selectedFormat.execute(paths)
        } catch (e: IOException) {
            println("Не удалось выполнить экспорт данных: $e")
        }

        println(
            """
            Данные успешно сохранены по следующим путям:
                Таблица операций: ${paths.operationsTable}
                Таблица счетов: ${paths.bankAccountTable}
                Таблица категорий: ${paths.categoryTable}
            """.trimIndent()
        )
    }

    override val title = "Экспорт данных"
}
