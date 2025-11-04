package com.flamycat.kpohw2.model.operation

import java.util.UUID

data class Operation(
    val details: OperationDetails,
    val id: UUID = UUID.randomUUID()
)
