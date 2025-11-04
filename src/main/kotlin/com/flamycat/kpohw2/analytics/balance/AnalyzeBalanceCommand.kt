package com.flamycat.kpohw2.analytics.balance

import com.flamycat.kpohw2.analytics.AnalyzerArgs
import com.flamycat.kpohw2.commands.Command
import org.springframework.stereotype.Service
import java.util.UUID

/**
 * Проанализировать баланс доходов и расходов.
 */
@Service
class AnalyzeBalanceCommand(
    private val balanceAnalyzerService: BalanceAnalyzerService
) : Command<BalanceAnalyzerService.Report?, AnalyzerArgs> {
    /**
     * Выполнить команду.
     * @param args аргументы для сервиса аналитики
     */
    override fun execute(args: AnalyzerArgs): BalanceAnalyzerService.Report? {
        return balanceAnalyzerService.analyze(args.accountId)
    }

    override val title: String
        get() = "Баланс доходов и расходов"
}
