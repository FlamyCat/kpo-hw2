package com.flamycat.kpohw2.serialization.services.yaml

import com.flamycat.kpohw2.repositories.*
import com.flamycat.kpohw2.serialization.SerializationPaths
import com.flamycat.kpohw2.serialization.services.DeserializationService
import com.flamycat.kpohw2.serialization.services.ImportService
import com.flamycat.kpohw2.serialization.yaml
import kotlinx.serialization.decodeFromString
import org.springframework.stereotype.Service

@Service
class YamlDeserializationService(
    bankAccountRepository: BankAccountRepository,
    categoryRepository: CategoryRepository,
    operationsRepository: OperationsRepository
): DeserializationService(bankAccountRepository, categoryRepository, operationsRepository) {
    override fun deserializeBankAccountTable(serialized: String): BankAccountTable = yaml.decodeFromString(serialized)

    override fun deserializeCategoryTable(serialized: String): CategoryTable = yaml.decodeFromString(serialized)

    override fun deserializeOperationsTable(serialized: String): OperationsTable = yaml.decodeFromString(serialized)

    @Service
    class ExecuteCommand(
        private val yamlDeserializationService: YamlDeserializationService
    ): ImportService.Submenu {
        override fun execute(args: SerializationPaths) {
            yamlDeserializationService.deserialize(args)
        }

        override val title = "YAML"
    }
}
