package com.flamycat.kpohw2.model.bankaccount

import java.util.UUID

data class BankAccount(
    val details: BankAccountDetails,
    val id: UUID = UUID.randomUUID()
)
