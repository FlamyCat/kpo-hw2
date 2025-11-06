package com.flamycat.kpohw2.serialization.services

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.repositories.*
import com.flamycat.kpohw2.serialization.SerializationPaths
import org.springframework.stereotype.Service
import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.StandardOpenOption

@Service
abstract class SerializationService(
    protected val bankAccountRepository: BankAccountRepository,
    protected val categoryRepository: CategoryRepository,
    protected val operationsRepository: OperationsRepository
): Command<Unit, SerializationPaths> {
    abstract fun serializeBankAccount(bankAccountTable: BankAccountTable): String
    abstract fun serializeCategoryTable(categoryTable: CategoryTable): String
    abstract fun serializeOperationsTable(operationsTable: OperationsTable): String

    override fun execute(args: SerializationPaths) {
        writeToFile(args.bankAccountTable, serializeBankAccount(bankAccountRepository.accounts))
        writeToFile(args.categoryTable, serializeCategoryTable(categoryRepository.categories))
        writeToFile(args.operationsTable, serializeOperationsTable(operationsRepository.operations))
    }

    private fun writeToFile(path: String, content: String) {
        val filePath = Paths.get(path)

        if (!Files.exists(filePath)) {
            Files.createFile(filePath)
        }

        Files.newBufferedWriter(filePath, StandardOpenOption.WRITE).use { writer ->
            writer.write(content)
        }
    }
}
