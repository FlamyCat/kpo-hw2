package com.flamycat.kpohw2.model.category

import com.flamycat.kpohw2.serialization.UuidSerializer
import com.flamycat.kpohw2.ui.HumanReadable
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Category(
    val details: CategoryDetails,
    @Contextual val id: UUID = UUID.randomUUID()
): HumanReadable {
    override fun format() = buildString {
        appendLine("ID: $id")
        appendLine(details.format())
    }
}
