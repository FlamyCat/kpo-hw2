package com.flamycat.kpohw2.analytics

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.commands.TimedCommand
import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.ui.MainPageSubmenu
import com.flamycat.kpohw2.ui.Option
import com.flamycat.kpohw2.ui.OptionsPromptService
import org.springframework.stereotype.Service
import java.util.*

@Service
class AnalyticsService(
    private val bankAccountRepository: BankAccountRepository,
    private val optionsPromptService: OptionsPromptService,
    private val analyzers: List<Command<Analyzer.Report, AnalyzerArgs>>
): Command<TimedCommand.Output<Analyzer.Report>?, Unit> {
    override fun execute(args: Unit): TimedCommand.Output<Analyzer.Report>? {
        val accounts = bankAccountRepository.getAccountIds().map { UuidOption(it) }

        if (accounts.isEmpty()) {
            println("В базе нет счетов, нечего анализировать")
            return null
        }

        val selectedAccountId =
            optionsPromptService.promptOptions(options = accounts, prompt = "Выберите желаемый счет: ")

        val selectedAnalyzer =
            TimedCommand(
                optionsPromptService.promptOptions(
                    options = analyzers,
                    prompt = "Выберите желаемый раздел аналитики: "
                )!!
            )

        val report = selectedAnalyzer.execute(AnalyzerArgs(selectedAccountId!!.uuid))

        return report
    }

    override val title: String
        get() = "Получить отчет об операциях"

    class UuidOption(val uuid: UUID): Option {
        override val title: String
            get() = uuid.toString()
    }

    @Service
    class ExecuteCommand(
        private var analyticsService: AnalyticsService
    ): MainPageSubmenu {
        override fun execute(args: Unit) {
            val report = analyticsService.execute(args)
            if (report != null) {
                println("Время выполнения: ${report.elapsed}")
                println("Отчет:")
                println(report.output.humanReadableDescription)
            }
        }

        override val title: String
            get() = analyticsService.title

    }
}