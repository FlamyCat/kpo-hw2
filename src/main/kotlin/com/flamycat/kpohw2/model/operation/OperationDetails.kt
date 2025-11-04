package com.flamycat.kpohw2.model.operation

import com.flamycat.kpohw2.model.MoneyFlowDirection
import java.time.LocalDate
import java.util.*

data class OperationDetails(
    val type: MoneyFlowDirection,
    val bankAccountId: UUID,
    val amount: Double,
    val date: LocalDate,
    val description: String = "",
    val categoryId: UUID
)
