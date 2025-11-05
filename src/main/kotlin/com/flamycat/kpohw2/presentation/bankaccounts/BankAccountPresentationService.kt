package com.flamycat.kpohw2.presentation.bankaccounts

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.repositories.BankAccountRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class BankAccountPresentationService(
    private val bankAccountRepository: BankAccountRepository,
    val commands: List<Commands>
) {
    fun displayAccountDetails(accountId: UUID) {
        val accountDetails = bankAccountRepository.accounts[accountId]?.details ?: run {
            println("Аккаунт с таким ID не найден")
            return
        }

        println("Детали аккаунта $accountId:")
        println(accountDetails.format())
    }

    sealed class Commands {
        @Service
        class ShowAll(val presentationService: BankAccountPresentationService): Commands(), Command<Unit, Unit> {
            override fun execute(args: Unit) {
                presentationService.displayAllAccounts()
            }

            override val title = "Все счета"
        }

        class ShowSpecific(val presentationService: BankAccountPresentationService): Commands(), Command<Unit, UUID> {
            override fun execute(args: UUID) {
                presentationService.displayAccountDetails(args)
            }

            override val title = "Конкретный счет"
        }
    }
}