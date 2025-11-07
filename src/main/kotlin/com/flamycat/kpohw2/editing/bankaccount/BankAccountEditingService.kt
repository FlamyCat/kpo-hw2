package com.flamycat.kpohw2.editing.bankaccount

import com.flamycat.kpohw2.editing.EditingService
import com.flamycat.kpohw2.model.bankaccount.BankAccountDetails
import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.ui.UuidOptionsPromptService
import org.springframework.stereotype.Service
import java.util.*

@Service
class BankAccountEditingService(
    private val bankAccountRepository: BankAccountRepository,
    private val uuidOptionsPromptService: UuidOptionsPromptService
) {
    fun promptIdAndEdit() {
        if (bankAccountRepository.accounts.isEmpty()) {
            println("В банке нет счетов")
            return
        }

        val accountId = promptAccountId()

        val currentAccount = bankAccountRepository.accounts[accountId]
        if (currentAccount == null) {
            println("Ошибка: Счёт с ID $accountId не найден.")
            return
        }

        val currentDetails = currentAccount.details
        println("Текущие данные счёта $accountId:")
        println(currentDetails.format())

        val newName = promptNewName(currentDetails.name)
        val newBalance = promptNewBalance(currentDetails.balance)

        val updatedDetails = BankAccountDetails(name = newName, balance = newBalance)
        bankAccountRepository.updateAccount(accountId, updatedDetails)

        println("Данные счёта $accountId успешно обновлены.")
    }

    private fun promptAccountId(): UUID {
        return uuidOptionsPromptService.promptOptions(
            options = bankAccountRepository.accounts.keys.toList(),
            prompt = "Выберите интересующий Вас счет:"
        )!!
    }

    private fun promptNewName(currentName: String): String {
        print(
            "Введите новое название счёта " +
                    "(текущее: '$currentName'. Оставьте пустым, чтобы оставить прежнее значение): "
        )
        var newName = readln().trim()
        if (newName.isEmpty()) {
            newName = currentName
        }
        return newName
    }

    private fun promptNewBalance(currentBalance: Double): Double {
        print("Введите новый баланс (текущий: $currentBalance. Оставьте пустым, чтобы оставить прежнее значение): ")
        var input = readln().trim()
        if (input.isEmpty()) {
            return currentBalance
        }

        while (true) {
            try {
                return input.toDouble()
            } catch (_: NumberFormatException) {
                print("Введённое значение не является числом. Попробуйте снова: ")
                input = readln().trim()
            }
        }
    }

    @Service
    class ExecuteCommand(
        private val service: BankAccountEditingService
    ): EditingService.Submenu {
        override fun execute(args: Unit) {
            service.promptIdAndEdit()
        }

        override val title = "Редактировать счёт в банке"
    }
}