package com.flamycat.kpohw2.model.operation

import com.flamycat.kpohw2.model.MoneyFlowDirection
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.time.LocalDate
import java.util.*

@Serializable
data class OperationDetails(
    val type: MoneyFlowDirection,
    @Contextual val bankAccountId: UUID,
    var amount: Double,
    @Contextual var date: LocalDate,
    var description: String = "",
    @Contextual var categoryId: UUID
)
