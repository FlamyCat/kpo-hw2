package com.flamycat.kpohw2.model.operation

import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.ui.HumanReadable
import kotlinx.datetime.LocalDate
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class OperationDetails(
    val type: MoneyFlowDirection,
    @Contextual val bankAccountId: UUID,
    var amount: Double,
    @Contextual var date: LocalDate,
    var description: String = "",
    @Contextual var categoryId: UUID
)
