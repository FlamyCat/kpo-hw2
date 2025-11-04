package com.flamycat.kpohw2.serialization.services.yaml

import com.charleskorn.kaml.Yaml
import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.repositories.BankAccountTable
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.repositories.CategoryTable
import com.flamycat.kpohw2.repositories.OperationsRepository
import com.flamycat.kpohw2.repositories.OperationsTable
import com.flamycat.kpohw2.serialization.services.DeserializationService
import kotlinx.serialization.decodeFromString
import org.springframework.stereotype.Service

@Service
class YamlDeserializationService(
    bankAccountRepository: BankAccountRepository,
    categoryRepository: CategoryRepository,
    operationsRepository: OperationsRepository
): DeserializationService(bankAccountRepository, categoryRepository, operationsRepository) {
    override fun deserializeBankAccountTable(serialized: String): BankAccountTable = Yaml.default.decodeFromString(serialized)

    override fun deserializeCategoryTable(serialized: String): CategoryTable = Yaml.default.decodeFromString(serialized)

    override fun deserializeOperationsTable(serialized: String): OperationsTable = Yaml.default.decodeFromString(serialized)

    override val title = "Импорт (YAML)"
}
