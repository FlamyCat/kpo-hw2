package com.flamycat.kpohw2.serialization.services.json

import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.repositories.BankAccountTable
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.repositories.CategoryTable
import com.flamycat.kpohw2.repositories.OperationsRepository
import com.flamycat.kpohw2.repositories.OperationsTable
import com.flamycat.kpohw2.serialization.json
import com.flamycat.kpohw2.serialization.services.DeserializationService
import org.springframework.stereotype.Service

@Service
class JsonDeserializationService(
    bankAccountRepository: BankAccountRepository,
    categoryRepository: CategoryRepository,
    operationsRepository: OperationsRepository
): DeserializationService(bankAccountRepository, categoryRepository, operationsRepository) {
    override fun deserializeBankAccountTable(serialized: String): BankAccountTable = json.decodeFromString(serialized)

    override fun deserializeCategoryTable(serialized: String): CategoryTable = json.decodeFromString(serialized)

    override fun deserializeOperationsTable(serialized: String): OperationsTable = json.decodeFromString(serialized)

    override val title: String = "JSON"
}
