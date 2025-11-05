package com.flamycat.kpohw2.presentation

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.model.bankaccount.BankAccount
import org.springframework.stereotype.Service

@Service
class BankAccountPresentationService: Command<Unit, List<BankAccount>> {
    override fun execute(args: List<BankAccount>) {
        println("Список всех счетов в банке:")
        args.forEach {
            println(it.format())
        }
    }

    override val title = "Список счетов"
}
