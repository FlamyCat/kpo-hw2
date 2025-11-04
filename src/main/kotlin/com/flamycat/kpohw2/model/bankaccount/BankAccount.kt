package com.flamycat.kpohw2.model.bankaccount

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.*

@Serializable
data class BankAccount(
    val details: BankAccountDetails,
    @Contextual val id: UUID = UUID.randomUUID()
)
