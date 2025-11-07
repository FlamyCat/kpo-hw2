package com.flamycat.kpohw2.repositories

import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.model.operation.Operation
import com.flamycat.kpohw2.model.operation.OperationDetails
import com.flamycat.kpohw2.model.operation.OperationFactory
import org.springframework.stereotype.Repository
import java.util.*

typealias OperationsTable = Map<UUID, List<Operation>>

/**
 * Хранилище операций (in-memory).
 */
@Repository
class OperationsRepository(
    private val operationFactory: OperationFactory,
    private val bankAccountRepository: BankAccountRepository
) {
    private val _operations = mutableMapOf<UUID, MutableList<Operation>>()

    /**
     * Таблица операций.
     *
     * Ключ - ID счета в банке.
     *
     * Значение - список операций для счета.
     */
    val operations: OperationsTable
        get() = _operations

    fun addOperation(operationDetails: OperationDetails) {
        val account = bankAccountRepository.accounts[operationDetails.bankAccountId] ?: return

        val operation = operationFactory.create(operationDetails)

        val operationsForCurrentAccount = _operations.getOrPut(operationDetails.bankAccountId, ::mutableListOf)
        operationsForCurrentAccount.add(operation)

        account.details.balance += when (operationDetails.type) {
            MoneyFlowDirection.Income -> operationDetails.amount
            MoneyFlowDirection.Expense -> -operationDetails.amount
        }
    }

    fun getOperationsForAccount(accountId: UUID): List<Operation>? = _operations[accountId]

    fun getOperation(accountId: UUID, operationId: UUID) = _operations[accountId]?.find { it.id == operationId }

    fun deleteOperation(accountId: UUID, operationId: UUID) {
        _operations[accountId]?.removeIf { it.id == operationId }
    }

    /**
     * Перезаписать таблицу операций.
     */
    fun load(operations: OperationsTable) {
        operations.forEach { (accountId, operationsForAccount) ->
            _operations[accountId] = operationsForAccount.toMutableList()
        }
    }

    fun updateOperation(accountId: UUID, operationId: UUID, newOperationDetails: OperationDetails) {
        val operation = _operations[accountId]?.find { it.id == operationId } ?: return
        updateAccountBalance(accountId, operation, newOperationDetails)
        operation.details = newOperationDetails
    }

    private fun updateAccountBalance(
        accountId: UUID,
        operation: Operation,
        newOperationDetails: OperationDetails
    ) {
        val oldDetails = operation.details
        val account = bankAccountRepository.accounts[accountId] ?: return

        when (Pair(oldDetails.type, newOperationDetails.type)) {
            Pair(MoneyFlowDirection.Income, MoneyFlowDirection.Expense) -> {
                account.details.balance -= oldDetails.amount + newOperationDetails.amount
            }

            Pair(MoneyFlowDirection.Expense, MoneyFlowDirection.Income) -> {
                account.details.balance += oldDetails.amount + newOperationDetails.amount
            }

            Pair(MoneyFlowDirection.Income, MoneyFlowDirection.Income) -> {
                account.details.balance -= oldDetails.amount - newOperationDetails.amount
            }

            Pair(MoneyFlowDirection.Expense, MoneyFlowDirection.Expense) -> {
                account.details.balance += oldDetails.amount - newOperationDetails.amount
            }
        }
    }
}