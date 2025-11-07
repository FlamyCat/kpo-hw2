package com.flamycat.kpohw2.serialization.services

import com.flamycat.kpohw2.repositories.*
import com.flamycat.kpohw2.serialization.SerializationPaths
import org.springframework.stereotype.Service
import java.nio.file.Files
import java.nio.file.NoSuchFileException
import java.nio.file.Paths

@Service
abstract class DeserializationService(
    protected val bankAccountRepository: BankAccountRepository,
    protected val categoryRepository: CategoryRepository,
    protected val operationsRepository: OperationsRepository
) {
    abstract fun deserializeBankAccountTable(serialized: String): BankAccountTable
    abstract fun deserializeCategoryTable(serialized: String): CategoryTable
    abstract fun deserializeOperationsTable(serialized: String): OperationsTable

    fun deserialize(paths: SerializationPaths) {
        readSerializedTable(paths.bankAccountTable)
            ?.let(::deserializeBankAccountTable)
            ?.let(bankAccountRepository::load)

        readSerializedTable(paths.categoryTable)
            ?.let(::deserializeCategoryTable)
            ?.let(categoryRepository::load)

        readSerializedTable(paths.operationsTable)
            ?.let(::deserializeOperationsTable)
            ?.let(operationsRepository::load)
    }

    fun readSerializedTable(path: String): String? {
        val fullPath = Paths.get(path)

        return try {
            Files.readString(fullPath)
        } catch (_: NoSuchFileException) {
            println("Искомый файл (${fullPath.toAbsolutePath()}) не найден")
            null
        }
    }
}
