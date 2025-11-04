package com.flamycat.kpohw2.analytics.balance

import com.flamycat.kpohw2.analytics.Analyzer
import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.repositories.OperationsRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class BalanceAnalyzerService(
    private val operationsRepository: OperationsRepository
): Analyzer<BalanceAnalyzerService.Report> {
    override fun analyze(accountId: UUID): Report? {
        val operationsForAccountGrouped =
            operationsRepository.getOperationsForAccount(accountId)?.groupBy { it.details.type } ?: return null

        val totalIncome = operationsForAccountGrouped[MoneyFlowDirection.Income]?.sumOf { it.details.amount } ?: 0.0
        val totalExpenses = operationsForAccountGrouped[MoneyFlowDirection.Expense]?.sumOf { it.details.amount } ?: 0.0

        return Report(
            profitExpensesBalance = totalIncome - totalExpenses
        )
    }

    data class Report(
        val profitExpensesBalance: Double
    ): Analyzer.Report {
        override val humanReadableDescription: String
            get() = "Баланс доходов/расходов: $profitExpensesBalance"
    }
}
