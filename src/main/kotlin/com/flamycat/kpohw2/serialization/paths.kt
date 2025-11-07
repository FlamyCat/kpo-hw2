package com.flamycat.kpohw2.serialization

import com.flamycat.kpohw2.ui.HumanReadable
import java.nio.file.Paths

abstract class SerializationPaths: HumanReadable {
    abstract val suffix: String
    val bankAccountTable: String
        get() = "bank_accounts.$suffix"
    val categoryTable: String
        get() = "categories.$suffix"
    val operationsTable: String
        get() = "operations.$suffix"

    override fun format(): String {
        return buildString {
            appendLine("Таблица счетов: ${Paths.get(bankAccountTable).toAbsolutePath()}")
            appendLine("Таблица категорий: ${Paths.get(categoryTable).toAbsolutePath()}")
            appendLine("Таблица операций: ${Paths.get(operationsTable).toAbsolutePath()}")
        }
    }
}

object JsonSerializationPaths: SerializationPaths() {
    override val suffix = "json"
}

object YamlSerializationPaths: SerializationPaths() {
    override val suffix = "yaml"
}
