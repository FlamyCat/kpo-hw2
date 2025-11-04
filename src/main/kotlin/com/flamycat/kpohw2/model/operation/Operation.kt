package com.flamycat.kpohw2.model.operation

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Operation(
    val details: OperationDetails,
    @Contextual val id: UUID = UUID.randomUUID()
)
