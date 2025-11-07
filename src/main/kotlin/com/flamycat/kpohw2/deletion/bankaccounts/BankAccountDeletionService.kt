package com.flamycat.kpohw2.deletion.bankaccounts

import com.flamycat.kpohw2.deletion.DeletionService
import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.ui.promptUuid
import org.springframework.stereotype.Service

@Service
class BankAccountDeletionService(
    private val bankAccountRepository: BankAccountRepository
) {
    @Suppress("DuplicatedCode")
    fun promptIdAndDelete() {
        if (bankAccountRepository.accounts.isEmpty()) {
            println("В банке не зарегистрировано счетов, нечего удалять")
            return
        }
        print("Введите интересующий Вас номер счета: ")
        val accountId = promptUuid()
        val account = bankAccountRepository.accounts[accountId]
        if (account != null) {
            bankAccountRepository.deleteAccount(accountId)
            println("Счёт с ID $accountId успешно удалён.")
        } else {
            println("Счёт с ID $accountId не найден.")
        }
    }

    @Service
    class ExecuteCommand(
        private val service: BankAccountDeletionService
    ): DeletionService.Submenu {
        override fun execute(args: Unit) {
            service.promptIdAndDelete()
        }

        override val title = "Удалить счёт в банке"
    }
}