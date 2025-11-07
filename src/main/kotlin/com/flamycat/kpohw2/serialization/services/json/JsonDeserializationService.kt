package com.flamycat.kpohw2.serialization.services.json

import com.flamycat.kpohw2.repositories.*
import com.flamycat.kpohw2.serialization.SerializationPaths
import com.flamycat.kpohw2.serialization.json
import com.flamycat.kpohw2.serialization.services.DeserializationService
import com.flamycat.kpohw2.serialization.services.ImportService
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

    @Service
    class ExecuteCommand(
        private val jsonDeserializationService: JsonDeserializationService
    ): ImportService.Submenu {
        override fun execute(args: SerializationPaths) {
            jsonDeserializationService.deserialize(args)
        }

        override val title = "JSON"
    }
}
