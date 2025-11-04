package com.flamycat.kpohw2.model.category

import com.flamycat.kpohw2.model.MoneyFlowDirection
import kotlinx.serialization.Serializable

@Serializable
data class CategoryDetails(
    val type: MoneyFlowDirection,
    val name: String
)
