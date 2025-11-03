package com.flamycat.kpohw2.category

import java.util.UUID

data class Category(
    val details: CategoryDetails,
    val id: UUID = UUID.randomUUID()
)
