package com.flamycat.kpohw2.model.category

import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.ui.HumanReadable
import kotlinx.serialization.Serializable

@Serializable
data class CategoryDetails(
    val type: MoneyFlowDirection,
    val name: String
): HumanReadable {
    override fun format() = buildString {
        appendLine("Название: $name")
        appendLine("Тип: $type")
    }
}
