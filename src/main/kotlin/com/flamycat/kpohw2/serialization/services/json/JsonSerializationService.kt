package com.flamycat.kpohw2.serialization.services.json

import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.repositories.BankAccountTable
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.repositories.CategoryTable
import com.flamycat.kpohw2.repositories.OperationsRepository
import com.flamycat.kpohw2.repositories.OperationsTable
import com.flamycat.kpohw2.serialization.json
import com.flamycat.kpohw2.serialization.services.SerializationService
import kotlinx.serialization.encodeToString
import org.springframework.stereotype.Service

@Service
class JsonSerializationService(
    bankAccountRepository: BankAccountRepository,
    categoryRepository: CategoryRepository,
    operationsRepository: OperationsRepository
): SerializationService(bankAccountRepository, categoryRepository, operationsRepository) {
    override fun serialize(bankAccountTable: BankAccountTable) = json.encodeToString(bankAccountTable)

    override fun serialize(categoryTable: CategoryTable) = json.encodeToString(categoryTable)

    override fun serialize(operationsTable: OperationsTable) = json.encodeToString(operationsTable)

    override val title: String = "JSON"
}
