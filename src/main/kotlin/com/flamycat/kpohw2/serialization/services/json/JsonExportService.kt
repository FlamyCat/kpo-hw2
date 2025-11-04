package com.flamycat.kpohw2.serialization.services.json

import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.repositories.BankAccountTable
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.repositories.CategoryTable
import com.flamycat.kpohw2.repositories.OperationsRepository
import com.flamycat.kpohw2.repositories.OperationsTable
import com.flamycat.kpohw2.serialization.services.ExportService
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.springframework.stereotype.Service

@Service
class JsonExportService(
    bankAccountRepository: BankAccountRepository,
    categoryRepository: CategoryRepository,
    operationsRepository: OperationsRepository
): ExportService(bankAccountRepository, categoryRepository, operationsRepository) {
    override fun serialize(bankAccountTable: BankAccountTable) = Json.encodeToString(bankAccountTable)

    override fun serialize(categoryTable: CategoryTable) = Json.encodeToString(categoryTable)

    override fun serialize(operationsTable: OperationsTable) = Json.encodeToString(operationsTable)

    override val title: String = "Экспорт (JSON)"
}
