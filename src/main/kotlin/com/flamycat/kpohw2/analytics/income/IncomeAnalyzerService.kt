package com.flamycat.kpohw2.analytics.income

import com.flamycat.kpohw2.analytics.Analyzer
import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.repositories.OperationsRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class IncomeAnalyzerService(
    private val operationsRepository: OperationsRepository,
    private val categoryRepository: CategoryRepository
): Analyzer<IncomeAnalyzerService.Report> {
    // См. комментарий в ExpensesAnalyzerService
    @Suppress("DuplicatedCode")
    override fun analyze(accountId: UUID): Report? {
        val incomeOperations = operationsRepository.getOperationsForAccount(accountId)
            ?.filter { it.details.type == MoneyFlowDirection.Income } ?: return null

        val totalIncome = incomeOperations.sumOf { it.details.amount }
        val incomeByCategories = incomeOperations.groupBy { operation ->
            categoryRepository.categories[operation.details.categoryId]?.details?.name
        }.mapNotNull { (categoryName, operations) ->
            categoryName?.let { nonNullKey ->
                nonNullKey to operations.sumOf { it.details.amount }
            }
        }.toMap()

        return Report(
            totalIncome = totalIncome, profitByCategory = incomeByCategories
        )
    }

    data class Report(
        val totalIncome: Double, val profitByCategory: Map<String, Double>
    ): Analyzer.Report {
        override val humanReadableDescription
            get() = buildString {
                appendLine("Общий доход по счету: $totalIncome")
                appendLine("Доходы по категориям:")
                profitByCategory.forEach { (categoryName, amount) ->
                    append('\t')
                    appendLine("$categoryName: $amount")
                }.toString().trim()
            }
    }
}