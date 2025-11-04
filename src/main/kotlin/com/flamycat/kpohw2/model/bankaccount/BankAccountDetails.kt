package com.flamycat.kpohw2.model.bankaccount

import kotlinx.serialization.Serializable

/**
 * Основная информация о банковском счете.
 */
@Serializable
data class BankAccountDetails(
    val name: String,
    var balance: Double
)
