package com.flamycat.kpohw2.creation.bankaccount

import com.flamycat.kpohw2.creation.CreationService
import com.flamycat.kpohw2.model.bankaccount.BankAccountDetails
import com.flamycat.kpohw2.repositories.BankAccountRepository
import org.springframework.stereotype.Service

@Service
class BankAccountCreationService(
    private val bankAccountRepository: BankAccountRepository
) {

    fun promptDetailsAndCreate() {
        val name = promptName()
        val balance = promptBalance()

        val details = BankAccountDetails(name = name, balance = balance)
        bankAccountRepository.addAccount(details)

        println("Счёт \"$name\" с балансом $balance успешно создан.")
    }

    private fun promptName(): String {
        print("Введите название счёта: ")
        var name = readln().trim()

        while (name.isEmpty()) {
            print("Название счёта не может быть пустым. Попробуйте снова: ")
            name = readln().trim()
        }

        return name
    }

    private fun promptBalance(): Double {
        print("Введите начальный баланс: ")
        var input = readln().trim()

        while (true) {
            try {
                val balance = input.toDouble()
                return balance
            } catch (_: NumberFormatException) {
                print("Введённое значение не является вещественным числом. Попробуйте снова: ")
                input = readln().trim()
            }
        }
    }

    @Service
    class ExecuteCommand(
        private val service: BankAccountCreationService
    ): CreationService.Submenu {
        override fun execute(args: Unit) {
            service.promptDetailsAndCreate()
        }

        override val title = "Добавить счёт в банке"
    }
}