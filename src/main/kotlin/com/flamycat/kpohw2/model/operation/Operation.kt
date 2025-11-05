package com.flamycat.kpohw2.model.operation

import com.flamycat.kpohw2.ui.HumanReadable
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Operation(
    val details: OperationDetails,
    @Contextual val id: UUID = UUID.randomUUID()
): HumanReadable {
    override fun format() = buildString {
        appendLine("ID: $id")
        appendLine(details.format())
    }
}
