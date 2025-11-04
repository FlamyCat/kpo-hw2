package com.flamycat.kpohw2.model.bankaccount

import com.flamycat.kpohw2.ui.HumanReadable
import kotlinx.serialization.Serializable

/**
 * Основная информация о банковском счете.
 */
@Serializable
data class BankAccountDetails(
    val name: String,
    var balance: Double
): HumanReadable {
    override fun format() = buildString {
        appendLine("Название: $name")
        appendLine("Текущий баланс: $balance")
    }
}
