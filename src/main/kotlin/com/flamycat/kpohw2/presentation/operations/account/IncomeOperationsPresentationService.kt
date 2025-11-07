package com.flamycat.kpohw2.presentation.operations.account

import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.repositories.OperationsRepository
import org.springframework.stereotype.Service
import java.util.*

@Service
class IncomeOperationsPresentationService(
    private val operationsRepository: OperationsRepository
) {
    fun displayIncomeOperationsForAccount(accountId: UUID) {
        val operations = operationsRepository.getOperationsForAccount(accountId) ?: emptyList()
        val profits = operations.filter { it.details.type == MoneyFlowDirection.Income }
        if (profits.isNotEmpty()) {
            println("Доходы по счёту $accountId:")
            profits.forEach { operation ->
                println(operation.format())
            }
        } else {
            println("По счету нет доходов")
        }
    }

    @Service
    class ExecuteCommand(
        private val service: IncomeOperationsPresentationService
    ): AccountOperationPresentationService.Submenu {
        override fun execute(args: UUID) {
            service.displayIncomeOperationsForAccount(args)
        }

        override val title = "Только доходы"
    }
}