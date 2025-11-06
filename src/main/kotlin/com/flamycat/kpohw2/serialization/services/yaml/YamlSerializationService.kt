package com.flamycat.kpohw2.serialization.services.yaml

import com.flamycat.kpohw2.repositories.*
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
    override fun serialize(bankAccountTable: BankAccountTable): String = yaml.encodeToString(bankAccountTable)

    override fun serialize(categoryTable: CategoryTable): String = yaml.encodeToString(categoryTable)

    override fun serialize(operationsTable: OperationsTable): String = yaml.encodeToString(operationsTable)

    override val title = "YAML"
}
