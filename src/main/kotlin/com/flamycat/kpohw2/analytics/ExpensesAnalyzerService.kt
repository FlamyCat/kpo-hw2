package com.flamycat.kpohw2.analytics

import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.repositories.OperationsRepository
import org.springframework.stereotype.Service
import java.util.UUID
import kotlin.collections.component1
import kotlin.collections.component2

@Service
class ExpensesAnalyzerService(
    private val operationsRepository: OperationsRepository,
    private val categoryRepository: CategoryRepository
): Analyzer<ExpensesAnalyzerService.Report> {
    // Дублирующийся фрагмент - суммирование расходов/доходов. Единственный способ этого избежать - создать суперкласс
    // для ExpensesAnalyzerService и IncomeAnalyzerService с единственным методом, который будет выполнять суммирование.
    // Так можно сделать, но на мой взгляд, это бессмысленно, ведь повторяющийся фрагмент довольно простой и узкий
    // по смыслу.
    @Suppress("DuplicatedCode")
    override fun analyze(accountId: UUID): Report? {
        val expenseOperations = operationsRepository.getOperationsForAccount(accountId)
            ?.filter { it.details.type == MoneyFlowDirection.Expense } ?: return null

        val totalExpenses = expenseOperations.sumOf { it.details.amount }
        val expensesByCategories = expenseOperations.groupBy { operation ->
            categoryRepository.categories[operation.details.categoryId]?.details?.name
        }.mapNotNull { (categoryName, operations) ->
            categoryName?.let { nonNullKey ->
                nonNullKey to operations.sumOf { it.details.amount }
            }
        }.toMap()

        return Report(
            totalExpenses = totalExpenses, expensesByCategory = expensesByCategories
        )
    }

    data class Report(
        val totalExpenses: Double, val expensesByCategory: Map<String, Double>
    ): Analyzer.Report {
        override val humanReadableDescription
            get() = buildString {
                appendLine("Общие расходы по счету: $totalExpenses")
                appendLine("Расходы по категориям:")
                expensesByCategory.forEach { (categoryName, amount) ->
                    append('\t')
                    appendLine("$categoryName: $amount")
                }.toString().trim()
            }
    }
}
