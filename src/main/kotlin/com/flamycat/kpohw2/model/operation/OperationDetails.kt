package com.flamycat.kpohw2.model.operation

import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.ui.HumanReadable
import kotlinx.datetime.LocalDate
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.*

@Serializable
data class OperationDetails(
    val type: MoneyFlowDirection,
    @Contextual val bankAccountId: UUID,
    var amount: Double,
    var date: LocalDate,
    var description: String = "",
    @Contextual var categoryId: UUID
): HumanReadable {
    override fun format() = buildString {
        appendLine("ID счета: $bankAccountId")
        appendLine("Тип: $type")
        appendLine("Сумма: $amount")
        appendLine("Дата: $date")
        appendLine("Описание: $description")
        appendLine("ID категории: $categoryId")
    }
}
