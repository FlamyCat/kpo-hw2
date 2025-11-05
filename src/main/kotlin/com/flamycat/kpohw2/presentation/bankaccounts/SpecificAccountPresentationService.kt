package com.flamycat.kpohw2.presentation.bankaccounts

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.repositories.BankAccountRepository
import org.springframework.stereotype.Service
import java.util.UUID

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

    fun promptUuid(): UUID {
        print("Введите ID интересующего вас счета (в формате UUID): ")
        while (true) {
            try {
                return readln().let {
                    UUID.fromString(it)
                }
            } catch (_: IllegalArgumentException) {
                print("Введен невалидный UUID, попробуйте еще раз: ")
            }
        }
    }

    fun promptIdAndShow() {
        displayAccountDetails(promptUuid())
    }

    class ExecutePromptAndShowCommand(
        private val service: SpecificAccountPresentationService
    ): Command<Unit, Unit>, BankAccountPresentationService.Submenu {
        override fun execute(args: Unit) {
            service.promptIdAndShow()
        }

        override val title = "Посмотреть детали конкретного счета"
    }
}
