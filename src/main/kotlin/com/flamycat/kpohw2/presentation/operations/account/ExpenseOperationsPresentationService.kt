package com.flamycat.kpohw2.presentation.operations.account

import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.repositories.OperationsRepository
import org.springframework.stereotype.Service
import java.util.*

@Service
class ExpenseOperationsPresentationService(
    private val operationsRepository: OperationsRepository
) {
    fun displayExpenseOperationsForAccount(accountId: UUID) {
        val operations = operationsRepository.getOperationsForAccount(accountId) ?: emptyList()
        val expenses = operations.filter { it.details.type == MoneyFlowDirection.Expense }
        if (expenses.isNotEmpty()) {
            println("Расходы по счёту $accountId:")
            expenses.forEach { operation ->
                println(operation.format())
            }
        } else {
            println("По счету нет расходов")
        }
    }

    @Service
    class ExecuteCommand(
        private val service: ExpenseOperationsPresentationService
    ): AccountOperationPresentationService.Submenu {
        override fun execute(args: UUID) {
            service.displayExpenseOperationsForAccount(args)
        }

        override val title = "Только расходы"
    }
}