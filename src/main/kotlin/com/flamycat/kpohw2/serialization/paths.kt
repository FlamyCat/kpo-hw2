package com.flamycat.kpohw2.serialization

abstract class SerializationPaths {
    abstract val suffix: String
    val bankAccountTable = "bank_accounts.$suffix"
    val categoryTable: String = "categories.$suffix"
    val operationsTable: String = "operations.$suffix"
}

object JsonSerializationPaths : SerializationPaths() {
    override val suffix: String = "json"
}

object YamlSerializationPaths : SerializationPaths() {
    override val suffix: String = "yaml"
}
