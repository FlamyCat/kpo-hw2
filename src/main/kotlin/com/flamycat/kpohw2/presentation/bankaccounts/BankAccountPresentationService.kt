package com.flamycat.kpohw2.presentation.bankaccounts

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.presentation.PresentationService
import com.flamycat.kpohw2.ui.OptionsPromptService
import org.springframework.stereotype.Service

@Service
class BankAccountPresentationService(
    private val submenus: List<Submenu>,
    private val optionsPromptService: OptionsPromptService
) {
    fun promptAndExecuteNextAction() {
        optionsPromptService.promptOptions(submenus, "Что именно Вы хотите посмотреть?")!!.execute(Unit)
    }

    /**
     * Интерфейс-маркер для команд-подменю
     */
    interface Submenu: Command<Unit, Unit>

    @Service
    class ExecuteCommand(
        private val service: BankAccountPresentationService
    ): Command<Unit, Unit>, PresentationService.Submenu {
        override fun execute(args: Unit) {
            service.promptAndExecuteNextAction()
        }

        override val title = "Посмотреть информацию о счетах в банке"
    }
}