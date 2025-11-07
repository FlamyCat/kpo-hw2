package com.flamycat.kpohw2.presentation.bankaccounts

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.repositories.BankAccountRepository
import org.springframework.stereotype.Service

@Service
class AllAccountsPresentationService(private val bankAccountRepository: BankAccountRepository) {
    fun displayAllAccounts() {
        println("Список всех счетов в банке:")
        bankAccountRepository.accounts.values.forEach {
            println(it.format())
        }
    }

    @Service
    class ExecuteCommand(
        private val allAccountsPresentationService: AllAccountsPresentationService
    ): Command<Unit, Unit>, BankAccountPresentationService.Submenu {
        override fun execute(args: Unit) {
            allAccountsPresentationService.displayAllAccounts()
        }

        override val title = "Все счета"
    }
}
