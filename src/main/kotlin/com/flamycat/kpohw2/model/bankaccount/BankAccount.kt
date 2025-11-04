package com.flamycat.kpohw2.model.bankaccount

import com.flamycat.kpohw2.serialization.UuidSerializer
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class BankAccount(
    val details: BankAccountDetails,
    @Serializable(with = UuidSerializer::class) val id: UUID = UUID.randomUUID()
)
