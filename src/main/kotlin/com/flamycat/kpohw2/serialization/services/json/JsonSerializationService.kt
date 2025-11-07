package com.flamycat.kpohw2.serialization.services.json

import com.flamycat.kpohw2.repositories.*
import com.flamycat.kpohw2.serialization.SerializationPaths
import com.flamycat.kpohw2.serialization.json
import com.flamycat.kpohw2.serialization.services.ExportService
import com.flamycat.kpohw2.serialization.services.SerializationService
import kotlinx.serialization.encodeToString
import org.springframework.stereotype.Service

@Service
class JsonSerializationService(
    bankAccountRepository: BankAccountRepository,
    categoryRepository: CategoryRepository,
    operationsRepository: OperationsRepository
): SerializationService(bankAccountRepository, categoryRepository, operationsRepository) {
    override fun serializeBankAccount(bankAccountTable: BankAccountTable) = json.encodeToString(bankAccountTable)

    override fun serializeCategoryTable(categoryTable: CategoryTable) = json.encodeToString(categoryTable)

    override fun serializeOperationsTable(operationsTable: OperationsTable) = json.encodeToString(operationsTable)

    @Service
    class ExecuteCommand(
        private val jsonSerializationService: JsonSerializationService
    ): ExportService.Submenu {
        override fun execute(args: SerializationPaths) {
            jsonSerializationService.serialize(args)
        }

        override val title = "JSON"
    }
}
