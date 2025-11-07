package com.flamycat.kpohw2.presentation.operations.account

import com.flamycat.kpohw2.repositories.OperationsRepository
import org.springframework.stereotype.Service
import java.util.*

@Service
class AllAccountOperationsPresentationService(
    private val operationsRepository: OperationsRepository
) {
    fun displayAllOperationsForAccount(accountId: UUID) {
        val operations = operationsRepository.getOperationsForAccount(accountId) ?: emptyList()
        if (operations.isNotEmpty()) {
            println("Все операции по счёту $accountId:")
            operations.forEach { operation ->
                println(operation.format())
            }
        } else {
            println("По счету не было операций")
        }
    }

    @Service
    class ExecuteCommand(
        private val service: AllAccountOperationsPresentationService
    ): AccountOperationPresentationService.Submenu {
        override fun execute(args: UUID) {
            service.displayAllOperationsForAccount(args)
        }

        override val title = "Все операции"
    }
}