package com.flamycat.kpohw2.serialization.services.yaml

import com.charleskorn.kaml.Yaml
import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.repositories.BankAccountTable
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.repositories.CategoryTable
import com.flamycat.kpohw2.repositories.OperationsRepository
import com.flamycat.kpohw2.repositories.OperationsTable
import com.flamycat.kpohw2.serialization.services.SerializationService
import kotlinx.serialization.encodeToString
import org.springframework.stereotype.Service

@Service
class YamlSerializationService(
    bankAccountRepository: BankAccountRepository,
    categoryRepository: CategoryRepository,
    operationsRepository: OperationsRepository
): SerializationService(bankAccountRepository, categoryRepository, operationsRepository) {
    override fun serialize(bankAccountTable: BankAccountTable): String = Yaml.default.encodeToString(bankAccountTable)

    override fun serialize(categoryTable: CategoryTable): String = Yaml.default.encodeToString(categoryTable)

    override fun serialize(operationsTable: OperationsTable): String = Yaml.default.encodeToString(operationsTable)

    override val title = "Экспорт (YAML)"
}
