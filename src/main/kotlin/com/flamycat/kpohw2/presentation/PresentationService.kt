package com.flamycat.kpohw2.presentation

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.ui.MainPageSubmenu
import com.flamycat.kpohw2.ui.OptionsPromptService
import org.springframework.stereotype.Service

@Service
class PresentationService(
    private val submenus: List<Submenu>,
    private val optionsPromptService: OptionsPromptService
) {
    fun promptAndExecuteNextAction() {
        optionsPromptService.promptOptions(submenus, "Что именно Вы хотите посмотреть?")!!.execute(Unit)
    }

    interface Submenu: Command<Unit, Unit>

    @Service
    class ExecuteCommand(
        private val service: PresentationService
    ): Command<Unit, Unit>, MainPageSubmenu {
        override fun execute(args: Unit) {
            service.promptAndExecuteNextAction()
        }

        override val title = "Посмотреть данные"
    }
}