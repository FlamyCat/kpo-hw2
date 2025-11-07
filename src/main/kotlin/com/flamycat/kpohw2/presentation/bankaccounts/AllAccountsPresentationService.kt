package com.flamycat.kpohw2.presentation.bankaccounts

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.repositories.BankAccountRepository
import org.springframework.stereotype.Service

@Service
class AllAccountsPresentationService(private val bankAccountRepository: BankAccountRepository) {
    fun displayAllAccounts() {
        val accounts = bankAccountRepository.accounts.values
        if (accounts.isNotEmpty()) {
            println("Список всех счетов в банке:")
            accounts.forEach {
                println(it.format())
            }
        } else {
            println("В банке нет счетов")
        }
    }

    @Service
    class ExecuteCommand(
        private val allAccountsPresentationService: AllAccountsPresentationService
    ): BankAccountPresentationService.Submenu {
        override fun execute(args: Unit) {
            allAccountsPresentationService.displayAllAccounts()
        }

        override val title = "Все счета"
    }
}
