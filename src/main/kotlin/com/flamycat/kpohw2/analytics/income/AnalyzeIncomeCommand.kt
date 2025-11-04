package com.flamycat.kpohw2.analytics.income

import com.flamycat.kpohw2.analytics.AnalyzerArgs
import com.flamycat.kpohw2.commands.Command
import org.springframework.stereotype.Service

/**
 * Проанализировать доходы.
 */
@Service
class AnalyzeIncomeCommand(
    private val incomeAnalyzerService: IncomeAnalyzerService
): Command<IncomeAnalyzerService.Report?, AnalyzerArgs> {
    /**
     * Выполнить команду.
     * @param args аргументы для сервиса аналитики
     */
    override fun execute(args: AnalyzerArgs) = incomeAnalyzerService.analyze(args.accountId)

    override val title: String
        get() = "Доходы (общие и по категориям)"
}
