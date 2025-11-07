package com.flamycat.kpohw2.deletion.operation

import com.flamycat.kpohw2.deletion.DeletionService
import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.repositories.OperationsRepository
import com.flamycat.kpohw2.ui.promptUuid
import org.springframework.stereotype.Service

@Service
class OperationDeletionService(
    private val operationsRepository: OperationsRepository,
    private val bankAccountRepository: BankAccountRepository
) {
    fun promptIdsAndDelete() {
        if (operationsRepository.operations.isEmpty()) {
            println("В банке не зарегистрирован ни один счет, нет операций для удаления")
            return
        }

        print("Введите ID интересующего Вас счета: ")
        val accountId = promptUuid()
        val operations = operationsRepository.getOperationsForAccount(accountId)
        if (operations.isNullOrEmpty()) {
            println("Операции по счёту с ID $accountId не найдены.")
            return
        }

        print("Введите ID интересующей Вас операции: ")
        val operationId = promptUuid()
        val operation = operations.find { it.id == operationId }
        if (operation == null) {
            println("Операция с ID $operationId на счёте $accountId не найдена.")
            return
        }

        operationsRepository.deleteOperation(accountId, operationId)
        println("Операция с ID $operationId на счёте $accountId успешно удалена.")

        if (promptShouldRecalculateBalance()) {
            val amount = operation.details.amount
            when (operation.details.type) {
                MoneyFlowDirection.Income -> {
                    bankAccountRepository.updateBalance(accountId, -amount)
                    println("Баланс счёта $accountId уменьшен на $amount.")
                }

                MoneyFlowDirection.Expense -> {
                    bankAccountRepository.updateBalance(accountId, amount)
                    println("Баланс счёта $accountId увеличен на $amount.")
                }
            }
        }
    }

    private fun promptShouldRecalculateBalance(): Boolean {
        print("Хотите ли Вы пересчитать баланс счёта? (y/n): ")
        val input = readln().trim().lowercase()
        return input in setOf("y", "yes", "да", "д")
    }

    @Service
    class ExecuteCommand(
        private val service: OperationDeletionService
    ): DeletionService.Submenu {
        override fun execute(args: Unit) {
            service.promptIdsAndDelete()
        }

        override val title = "Удалить операцию"
    }
}