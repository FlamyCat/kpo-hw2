package com.flamycat.kpohw2.serialization.services.yaml

import com.flamycat.kpohw2.repositories.*
import com.flamycat.kpohw2.serialization.SerializationPaths
import com.flamycat.kpohw2.serialization.services.ExportService
import com.flamycat.kpohw2.serialization.services.SerializationService
import com.flamycat.kpohw2.serialization.yaml
import kotlinx.serialization.encodeToString
import org.springframework.stereotype.Service

@Service
class YamlSerializationService(
    bankAccountRepository: BankAccountRepository,
    categoryRepository: CategoryRepository,
    operationsRepository: OperationsRepository
): SerializationService(bankAccountRepository, categoryRepository, operationsRepository) {
    override fun serializeBankAccount(bankAccountTable: BankAccountTable): String =
        yaml.encodeToString(bankAccountTable)

    override fun serializeCategoryTable(categoryTable: CategoryTable): String = yaml.encodeToString(categoryTable)

    override fun serializeOperationsTable(operationsTable: OperationsTable): String =
        yaml.encodeToString(operationsTable)

    @Service
    class ExecuteCommand(
        private val yamlSerializationService: YamlSerializationService
    ): ExportService.Submenu {
        override fun execute(args: SerializationPaths) {
            yamlSerializationService.serialize(args)
        }

        override val title = "YAML"
    }
}
