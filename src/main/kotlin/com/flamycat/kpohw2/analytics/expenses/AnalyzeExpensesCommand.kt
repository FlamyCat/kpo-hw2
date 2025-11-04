package com.flamycat.kpohw2.analytics.expenses

import com.flamycat.kpohw2.commands.Command
import org.springframework.stereotype.Service
import java.util.UUID

/**
 * Проанализировать расходы.
 */
@Service
class AnalyzeExpensesCommand(
    private val expensesAnalyzerService: ExpensesAnalyzerService
): Command<ExpensesAnalyzerService.Report?, AnalyzeExpensesCommand.Args> {
    /**
     * Выполнить команду.
     * @param args аргументы для сервиса аналитики
     */
    override fun execute(args: Args): ExpensesAnalyzerService.Report? {
        return expensesAnalyzerService.analyze(args.accountId)
    }

    override val title: String
        get() = "Расходы (общие и по категориям)"

    data class Args(
        val accountId: UUID
    )
}
