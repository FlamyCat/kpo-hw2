package com.flamycat.kpohw2.presentation.bankaccounts

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.ui.promptUuid
import org.springframework.stereotype.Service
import java.util.*

@Service
class SpecificAccountPresentationService(private val bankAccountRepository: BankAccountRepository) {
    fun displayAccountDetails(accountId: UUID) {
        val accountDetails = bankAccountRepository.accounts[accountId]?.details ?: run {
            println("Аккаунт с таким ID не найден")
            return
        }

        println("Детали аккаунта $accountId:")
        println(accountDetails.format())
    }

    fun promptIdAndShow() {
        print("Введите ID интересующего Вас счета: ")
        displayAccountDetails(promptUuid())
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
