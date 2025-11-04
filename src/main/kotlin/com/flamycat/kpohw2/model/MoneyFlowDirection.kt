package com.flamycat.kpohw2.model

/**
 * Прибыль и убытки
 */
enum class MoneyFlowDirection {
    Income, Expense;

    override fun toString() = if (this == Income) {
        "Доходы"
    } else {
        "Расходы"
    }
}