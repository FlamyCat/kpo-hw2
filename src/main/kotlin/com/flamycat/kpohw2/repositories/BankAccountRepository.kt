package com.flamycat.kpohw2.repositories

import com.flamycat.kpohw2.model.bankaccount.BankAccount
import com.flamycat.kpohw2.model.bankaccount.BankAccountDetails
import com.flamycat.kpohw2.model.bankaccount.BankAccountFactory
import org.springframework.stereotype.Repository
import java.util.UUID

typealias BankAccountTable = Map<UUID, BankAccount>

@Repository
class BankAccountRepository(
    private val bankAccountFactory: BankAccountFactory
) {

    private val _accounts = mutableMapOf<UUID, BankAccount>()
    val accounts: BankAccountTable
        get() = _accounts

    fun addAccount(accountDetails: BankAccountDetails) {
        val account = bankAccountFactory.create(accountDetails)

        _accounts[account.id] = account
    }

    fun deleteAccount(accountId: UUID) {
        _accounts.remove(accountId)
    }

    fun getAccountIds() = accounts.keys

    fun load(accounts: BankAccountTable) {
        accounts.forEach { (accountId, account) ->
            _accounts[accountId] = account
        }
    }

    fun updateBalance(accountId: UUID, amount: Double) {
        _accounts[accountId]?.let {
            it.details.balance += amount
        }
    }

    fun updateAccount(accountId: UUID, newAccountDetails: BankAccountDetails) {
        _accounts[accountId]?.let {
            it.details = newAccountDetails
        }
    }
}
