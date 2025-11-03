package com.flamycat.kpohw2.model.bankaccount

import org.springframework.stereotype.Service

@Service
class BankAccountFactory {
    fun create(details: BankAccountDetails): BankAccount {
        validate(details)

        return BankAccount(details)
    }

    private fun validate(details: BankAccountDetails) {
        require(details.name.isNotEmpty())
    }
}