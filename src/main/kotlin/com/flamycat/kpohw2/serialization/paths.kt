package com.flamycat.kpohw2.serialization

import com.flamycat.kpohw2.ui.HumanReadable
import java.nio.file.Paths

abstract class SerializationPaths: HumanReadable {
    abstract val suffix: String
    val bankAccountTable = "bank_accounts.$suffix"
    val categoryTable: String = "categories.$suffix"
    val operationsTable: String = "operations.$suffix"

    override fun format(): String {
        return buildString {
            appendLine("Таблица счетов: ${Paths.get(bankAccountTable)}")
            appendLine("Таблица категорий: ${Paths.get(categoryTable)}")
            appendLine("Таблица операций: ${Paths.get(operationsTable)}")
        }
    }
}

object JsonSerializationPaths: SerializationPaths() {
    override val suffix: String = "json"
}

object YamlSerializationPaths: SerializationPaths() {
    override val suffix: String = "yaml"
}
