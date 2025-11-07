package com.flamycat.kpohw2.ui

import org.springframework.stereotype.Service

/**
 * Сервис, запрашивающий у пользователя выбор опции.
 */
@Service
class OptionsPromptService {
    /**
     * Запросить выбор одной из опций.
     * @param [options] опции, которые нужно представить пользователю
     * @param [prompt] (опциональный) сообщение, которое нужно вывести перед списком опций
     * @return Выбранная опция или null, если список опций пустой
     */
    fun <OptionType: Option> promptOptions(
        options: List<OptionType>, prompt: String? = null
    ): OptionType? {
        if (options.isEmpty()) return null
        prompt?.let(::println)

        options.forEachIndexed { index, option ->
            println("${index + 1}) ${option.title}")
        }

        print("Введите номер желаемой опции из списка: ")

        while (true) {
            val input = readln()

            val optionIndex = input.toIntOrNull()?.let { it - 1 } ?: run {
                println("Ввод не является целым числом")
                requestRetry()
                continue
            }

            if (optionIndex > options.size) {
                println("В списке нет опции с таким номером")
                requestRetry()
                continue
            }

            return options[optionIndex]
        }
    }

    private fun requestRetry() {
        print("Попробуйте еще раз: ")
    }
}
