package com.flamycat.kpohw2.analytics.balance

import com.flamycat.kpohw2.commands.Command
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class AnalyzeBalanceCommand(
    private val balanceAnalyzerService: BalanceAnalyzerService
) : Command<BalanceAnalyzerService.Report?, AnalyzeBalanceCommand.Args> {
    override fun execute(args: Args): BalanceAnalyzerService.Report? {
        return balanceAnalyzerService.analyze(args.accountId)
    }

    override val title: String
        get() = "Баланс доходов и расходов"

    data class Args(
        val accountId: UUID
    )
}
