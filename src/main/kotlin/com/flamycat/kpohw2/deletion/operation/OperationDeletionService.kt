package com.flamycat.kpohw2.deletion.operation

import com.flamycat.kpohw2.deletion.DeletionService
import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.model.operation.Operation
import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.repositories.OperationsRepository
import com.flamycat.kpohw2.ui.UuidOptionsPromptService
import org.springframework.stereotype.Service

@Service
class OperationDeletionService(
    private val operationsRepository: OperationsRepository,
    private val bankAccountRepository: BankAccountRepository,
    private val uuidOptionsPromptService: UuidOptionsPromptService
) {
    fun promptIdsAndDelete() {
        if (operationsRepository.operations.isEmpty()) {
            println("Нет операций для удаления")
            return
        }

        val accountId = uuidOptionsPromptService.promptOptions(
            options = bankAccountRepository.accounts.keys.toList(),
            prompt = "Введите ID интересующего Вас счета:",
            emptyListMessage = "Не найдено ни одного счета в банке."
        ) ?: return

        val operations = operationsRepository.getOperationsForAccount(accountId)
        if (operations.isNullOrEmpty()) {
            println("Операции по счёту с ID $accountId не найдены.")
            return
        }

        val operationId = uuidOptionsPromptService.promptOptions(
            options = operations.map(Operation::id),
            prompt = "Введите ID интересующей Вас операции:",
        )!!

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