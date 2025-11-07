package com.flamycat.kpohw2.presentation.operations.account

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.presentation.operations.OperationsPresentationService
import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.repositories.OperationsRepository
import com.flamycat.kpohw2.ui.OptionsPromptService
import com.flamycat.kpohw2.ui.UuidOptionsPromptService
import com.flamycat.kpohw2.ui.promptUuid
import org.springframework.stereotype.Service
import java.util.*

@Service
class AccountOperationPresentationService(
    private val operationsRepository: OperationsRepository,
    private val submenus: List<Submenu>,
    private val optionsPromptService: OptionsPromptService,
    private val uuidOptionsPromptService: UuidOptionsPromptService,
    private val bankAccountRepository: BankAccountRepository
) {
    fun promptAccountAndExecuteNextAction() {
        val accountId = uuidOptionsPromptService.promptOptions(
            options = bankAccountRepository.accounts.keys.toList(),
            prompt = "Выберите интересующий Вас счет:",
            emptyListMessage = "Не найдено ни одного счета"
        ) ?: return

        val operations = operationsRepository.getOperationsForAccount(accountId)
        if (operations.isNullOrEmpty()) {
            println("Операции по счёту с ID $accountId не найдены.")
            return
        }

        optionsPromptService.promptOptions(submenus, "Какие операции по счёту $accountId вы хотите посмотреть?")!!
            .execute(accountId)
    }

    /**
     * Интерфейс-маркер для команд-подменю, специфичных для счёта.
     * Включает ID счёта, для которого нужно отобразить операции.
     */
    interface Submenu: Command<Unit, UUID>

    @Service
    class ExecuteCommand(
        private val service: AccountOperationPresentationService
    ): OperationsPresentationService.Submenu {
        override fun execute(args: Unit) {
            service.promptAccountAndExecuteNextAction()
        }

        override val title = "Операции по счёту"
    }
}