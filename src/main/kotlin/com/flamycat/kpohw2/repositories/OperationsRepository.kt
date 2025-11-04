package com.flamycat.kpohw2.repositories

import com.flamycat.kpohw2.model.operation.Operation
import com.flamycat.kpohw2.model.operation.OperationDetails
import com.flamycat.kpohw2.model.operation.OperationFactory
import org.springframework.stereotype.Repository
import java.util.*

/**
 * Хранилище операций (in-memory).
 */
@Repository
class OperationsRepository(
    private val operationFactory: OperationFactory
) {
    /**
     * Таблица операций.
     *
     * Ключ - ID счета в банке.
     *
     * Значение - список операций для счета.
     */
    private val _operations = mutableMapOf<UUID, MutableList<Operation>>()

    fun addOperation(operationDetails: OperationDetails) {
        val operation = operationFactory.create(operationDetails)

        val operationsForCurrentAccount = _operations.getOrPut(operationDetails.bankAccountId, ::mutableListOf)
    }

    fun getOperationsForAccount(accountId: UUID): List<Operation>? = _operations[accountId]

    fun getOperation(accountId: UUID, operationId: UUID) = _operations[accountId]?.find { it.id == operationId }

    fun deleteOperation(accountId: UUID, operationId: UUID) {
        _operations[accountId]?.removeIf { it.id == operationId }
    }
}