package com.flamycat.kpohw2.model

import com.flamycat.kpohw2.ui.Option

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

    companion object {
        val options = MoneyFlowDirection.entries.map(::MoneyFlowDirectionOption)
    }
}

/**
 * Класс-обертка, позволяющий использовать значения MoneyFlowDirection внутри OptionsPrompt
 */
class MoneyFlowDirectionOption(val type: MoneyFlowDirection) : Option {
    override val title: String
        get() = type.toString()

    override fun toString() = title
}