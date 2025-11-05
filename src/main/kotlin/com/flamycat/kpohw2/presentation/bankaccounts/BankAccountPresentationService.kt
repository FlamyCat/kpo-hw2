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

    /**
     * Интерфейс-маркер для команд-подменю
     */
    interface Submenu
}