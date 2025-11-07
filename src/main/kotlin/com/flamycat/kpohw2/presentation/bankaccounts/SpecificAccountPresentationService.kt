package com.flamycat.kpohw2.presentation.bankaccounts

import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.ui.UuidOptionsPromptService
import org.springframework.stereotype.Service
import java.util.*

@Service
class SpecificAccountPresentationService(
    private val bankAccountRepository: BankAccountRepository,
    private val uuidOptionsPromptService: UuidOptionsPromptService
) {
    fun displayAccountDetails(accountId: UUID) {
        val accountDetails = bankAccountRepository.accounts[accountId]?.details ?: run {
            println("Аккаунт с таким ID не найден")
            return
        }

        println("Детали аккаунта $accountId:")
        println(accountDetails.format())
    }

    fun promptIdAndShow() {
        displayAccountDetails(
            uuidOptionsPromptService.promptOptions(
                options = bankAccountRepository.accounts.keys.toList(),
                prompt = "Выберите интересующий Вас счет:"
            )!!
        )
    }

    @Service
    class ExecutePromptAndShowCommand(
        private val service: SpecificAccountPresentationService
    ): BankAccountPresentationService.Submenu {
        override fun execute(args: Unit) {
            service.promptIdAndShow()
        }

        override val title = "Посмотреть детали конкретного счета"
    }
}
