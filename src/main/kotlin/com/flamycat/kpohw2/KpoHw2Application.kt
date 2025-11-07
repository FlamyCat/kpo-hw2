package com.flamycat.kpohw2

import com.flamycat.kpohw2.ui.MainPageSubmenu
import com.flamycat.kpohw2.ui.OptionsPromptService
import org.springframework.beans.factory.getBean
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class KpoHw2Application(
    private val submenus: List<MainPageSubmenu>,
    private val optionsPromptService: OptionsPromptService
) {
    fun run() {
        println("Добро пожаловать в банк!")
        while (true) {
            try {
                val selectedSubmenu = optionsPromptService.promptOptions(
                    submenus,
                    "Выберите действие:"
                )
                selectedSubmenu!!.execute(Unit)
            } catch (e: Exception) {
                if (e.message == "EOF has already been reached") {
                    return
                }

                println("Произошла ошибка: ${e.message}")
                e.printStackTrace()
                return
            }
        }
    }
}

fun main(args: Array<String>) {
    val context = runApplication<KpoHw2Application>(*args)

    val application = context.getBean<KpoHw2Application>()
    application.run()
}