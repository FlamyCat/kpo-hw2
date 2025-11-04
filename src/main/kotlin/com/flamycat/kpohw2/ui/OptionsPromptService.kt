package com.flamycat.kpohw2.ui

import org.springframework.stereotype.Service

/**
 * Сервис, запрашивающий у пользователя выбор опции.
 */
@Service
class OptionsPromptService(
    private val ioSource: IOSource
) {
    /**
     * Запросить выбор одной из опций.
     * @param [options] опции, которые нужно представить пользователю
     * @param [prompt] (опциональный) сообщение, которое нужно вывести перед списком опций
     * @return Выбранная опция
     */
    fun <OptionType: Option> promptOptions(
        options: List<OptionType>, prompt: String?
    ): OptionType {
        prompt?.let(ioSource::println)

        options.forEachIndexed { index, option ->
            ioSource.println("${index + 1}) $option")
        }

        ioSource.print("Введите номер желаемой опции из списка: ")

        while (true) {
            val input = ioSource.readln()

            val optionIndex = input.toIntOrNull()?.let { it - 1 } ?: run {
                ioSource.println("Ввод не является целым числом")
                requestRetry()
                continue
            }

            if (optionIndex > options.size) {
                ioSource.println("В списке нет опции с таким номером")
                requestRetry()
                continue
            }

            return options[optionIndex]
        }
    }

    private fun requestRetry() {
        ioSource.print("Попробуйте еще раз: ")
    }
}
