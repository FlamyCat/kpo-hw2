package com.flamycat.kpohw2.creation.operation

import com.flamycat.kpohw2.creation.CreationService
import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.model.operation.OperationDetails
import com.flamycat.kpohw2.repositories.BankAccountRepository
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.repositories.OperationsRepository
import com.flamycat.kpohw2.ui.OptionsPromptService
import com.flamycat.kpohw2.ui.UuidOptionsPromptService
import kotlinx.datetime.LocalDate
import kotlinx.datetime.format.char
import org.springframework.stereotype.Service
import java.util.*

@Service
class OperationCreationService(
    private val operationsRepository: OperationsRepository,
    private val bankAccountRepository: BankAccountRepository,
    private val categoryRepository: CategoryRepository,
    private val optionsPromptService: OptionsPromptService,
    private val uuidOptionsPromptService: UuidOptionsPromptService
) {

    fun promptDetailsAndCreate() {
        if (categoryRepository.categories.isEmpty()) {
            println("Сначала добавьте хотя бы одну категорию.")
            return
        }

        if (bankAccountRepository.accounts.isEmpty()) {
            println("Откройте хотя бы один счет для создания категории.")
            return
        }

        val accountId = promptAccountId()
        if (!bankAccountRepository.accounts.containsKey(accountId)) {
            println("Ошибка: Счёт с ID $accountId не найден.")
            return
        }

        val amount = promptAmount()
        val date = promptDate()
        val description = promptDescription()
        val categoryId = promptCategoryId()
        if (!categoryRepository.categories.containsKey(categoryId)) {
            println("Ошибка: Категория с ID $categoryId не найдена.")
            return
        }
        val type = categoryRepository.categories[categoryId]!!.details.type

        val details = OperationDetails(
            type = type,
            bankAccountId = accountId,
            amount = amount,
            date = date,
            description = description,
            categoryId = categoryId
        )

        operationsRepository.addOperation(details)
        println("Операция успешно создана и добавлена к счёту $accountId.")
    }

    private fun promptAccountId(): UUID {
        return uuidOptionsPromptService.promptOptions(
            options = bankAccountRepository.accounts.keys.toList(),
            prompt = "Выберите аккаунт, с которым хотите связать операцию:",
        )!!
    }

    private fun promptType(): MoneyFlowDirection {
        val allTypes = MoneyFlowDirection.options
        val selectedWrapper = optionsPromptService.promptOptions(allTypes, "Выберите тип операции:")
        return selectedWrapper!!.type
    }

    private fun promptAmount(): Double {
        print("Введите сумму операции: ")
        var input = readln().trim()

        while (true) {
            try {
                val amount = input.toDouble()
                if (amount > 0) {
                    return amount
                } else {
                    print("Сумма должна быть положительной. Попробуйте снова: ")
                    input = readln().trim()
                }
            } catch (_: NumberFormatException) {
                print("Введённое значение не является числом. Попробуйте снова: ")
                input = readln().trim()
            }
        }
    }

    private fun promptDate(): LocalDate {
        print("Введите дату операции (в формате YYYY-MM-DD): ")
        var input = readln().trim()
        val format = LocalDate.Format {
            year()
            char('-')
            monthNumber()
            char('-')
            day()
        }

        while (true) {
            try {
                return format.parse(input)
            } catch (_: IllegalArgumentException) {
                print("Введённая дата имеет неверный формат. Попробуйте снова (YYYY-MM-DD): ")
                input = readln().trim()
            }
        }
    }

    private fun promptDescription(): String {
        print("Введите описание операции (можно оставить пустым): ")
        return readln().trim()
    }

    private fun promptCategoryId(): UUID {
        return uuidOptionsPromptService.promptOptions(
            options = categoryRepository.categories.keys.toList(),
            prompt = "Выберите категорию операции:",
        )!!
    }

    @Service
    class ExecuteCommand(
        private val service: OperationCreationService
    ): CreationService.Submenu {
        override fun execute(args: Unit) {
            service.promptDetailsAndCreate()
        }

        override val title = "Добавить операцию"
    }
}