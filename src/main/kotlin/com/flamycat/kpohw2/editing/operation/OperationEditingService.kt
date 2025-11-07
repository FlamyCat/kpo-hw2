package com.flamycat.kpohw2.editing.operation

import com.flamycat.kpohw2.editing.EditingService
import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.model.operation.Operation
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
class OperationEditingService(
    private val operationsRepository: OperationsRepository,
    private val categoryRepository: CategoryRepository,
    private val optionsPromptService: OptionsPromptService,
    private val uuidOptionsPromptService: UuidOptionsPromptService,
    private val bankAccountRepository: BankAccountRepository
) {

    fun promptIdsAndEdit() {
        if (operationsRepository.operations.isEmpty()) {
            println("В банке нет счетов, нечего редактировать")
            return
        }

        val accountId = promptAccountId()

        val operationsForAccount = operationsRepository.operations[accountId]
        if (operationsForAccount.isNullOrEmpty()) {
            println("Ошибка: Операции по счёту с ID $accountId не найдены.")
            return
        }

        val operationId = promptOperationId(accountId)
        val operation = operationsForAccount.find { it.id == operationId }
        if (operation == null) {
            println("Ошибка: Операция с ID $operationId на счёте $accountId не найдена.")
            return
        }

        val currentDetails = operation.details
        println("Текущие данные операции $operationId на счёте $accountId:")
        println(currentDetails.format())

        val newType = promptNewType(currentDetails.type)
        val newAmount = promptNewAmount(currentDetails.amount)
        val newDate = promptNewDate(currentDetails.date)
        val newDescription = promptNewDescription(currentDetails.description)
        val newCategoryId = promptNewCategoryId(currentDetails.categoryId)

        if (!categoryRepository.categories.containsKey(newCategoryId)) {
            println("Ошибка: Категория с ID $newCategoryId не найдена.")
            return
        }

        val updatedDetails = OperationDetails(
            type = newType,
            bankAccountId = accountId,
            amount = newAmount,
            date = newDate,
            description = newDescription,
            categoryId = newCategoryId
        )

        operationsRepository.updateOperation(accountId, operationId, updatedDetails)

        println("Данные операции $operationId на счёте $accountId успешно обновлены.")
    }

    private fun promptAccountId(): UUID {
        return uuidOptionsPromptService.promptOptions(
            options = bankAccountRepository.accounts.keys.toList(),
            prompt = "Выберите счет, на котором находится операция:"
        )!!
    }

    private fun promptOperationId(accountId: UUID): UUID {
        return uuidOptionsPromptService.promptOptions(
            options = operationsRepository.operations[accountId]!!.map(Operation::id),
            prompt = "Выберите нужную операцию:"
        )!!
    }

    private fun promptNewType(currentType: MoneyFlowDirection): MoneyFlowDirection {
        print("Введите новый тип операции (введите 'т', чтобы оставить текущий '${currentType}'): ")
        val input = readln().trim().lowercase()
        if (input == "т" || input == "current" || input == "оставить" || input == "о") {
            return currentType
        }

        val allTypes = MoneyFlowDirection.options
        val selectedWrapper = optionsPromptService.promptOptions(allTypes, "Выберите новый тип операции:")
        return selectedWrapper!!.type
    }

    private fun promptNewAmount(currentAmount: Double): Double {
        print("Введите новую сумму (текущая: $currentAmount): ")
        var input = readln().trim()
        if (input.isEmpty()) {
            return currentAmount
        }

        while (true) {
            try {
                val newAmount = input.toDouble()
                if (newAmount > 0) {
                    return newAmount
                } else {
                    print("Сумма должна быть положительной. Попробуйте снова: ")
                    input = readln().trim()
                }
            } catch (_: NumberFormatException) {
                print(
                    "Введённое значение не является числом. Попробуйте снова (или оставьте пустым, чтобы сохранить" +
                            "прежнее значение: "
                )
                input = readln().trim()
                if (input.isEmpty()) {
                    return currentAmount
                }
            }
        }
    }

    private fun promptNewDate(currentDate: LocalDate): LocalDate {
        print(
            "Введите новую дату " +
                    "(в формате YYYY-MM-DD, текущая: $currentDate. Оставьте пустой, если не хотите менять): "
        )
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

    private fun promptNewDescription(currentDescription: String): String {
        print("Введите новое описание (текущее: '${currentDescription}'. Оставьте пустым, если не хотите менять): ")
        val newDescription = readln().trim()
        return newDescription.ifEmpty { currentDescription }
    }

    private fun promptNewCategoryId(currentCategoryId: UUID): UUID {
        print("Введите ID новой категории (текущая: $currentCategoryId): ")
        val input = readln().trim()
        if (input.isEmpty()) {
            return currentCategoryId
        }

        return try {
            UUID.fromString(input)
        } catch (_: IllegalArgumentException) {
            println("Введён невалидный UUID для категории, используется текущий ID $currentCategoryId.")
            currentCategoryId
        }
    }

    @Service
    class ExecuteCommand(
        private val service: OperationEditingService
    ): EditingService.Submenu {
        override fun execute(args: Unit) {
            service.promptIdsAndEdit()
        }

        override val title = "Редактировать операцию"
    }
}