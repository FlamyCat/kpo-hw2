package com.flamycat.kpohw2.model.category

import java.util.UUID

data class Category(
    val details: CategoryDetails,
    val id: UUID = UUID.randomUUID()
)
