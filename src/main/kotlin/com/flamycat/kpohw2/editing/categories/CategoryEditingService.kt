package com.flamycat.kpohw2.editing.categories

import com.flamycat.kpohw2.editing.EditingService
import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.model.category.CategoryDetails
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.ui.OptionsPromptService
import com.flamycat.kpohw2.ui.UuidOptionsPromptService
import org.springframework.stereotype.Service
import java.util.*

@Service
class CategoryEditingService(
    private val categoryRepository: CategoryRepository,
    private val optionsPromptService: OptionsPromptService,
    private val uuidOptionsPromptService: UuidOptionsPromptService
) {

    @Suppress("DuplicatedCode")
    fun promptIdAndEdit() {
        if (categoryRepository.categories.isEmpty()) {
            println("Список категорий пуст, нечего редактировать")
            return
        }

        val categoryId = promptCategoryId()

        val currentCategory = categoryRepository.categories[categoryId]
        if (currentCategory == null) {
            println("Ошибка: Категория с ID $categoryId не найдена.")
            return
        }

        val currentDetails = currentCategory.details
        println("Текущие данные категории $categoryId:")
        println(currentDetails.format())

        val newName = promptNewName(currentDetails.name)
        val newType = promptNewType(currentDetails.type)

        val updatedDetails = CategoryDetails(name = newName, type = newType)
        categoryRepository.updateCategory(categoryId, updatedDetails)

        println("Данные категории $categoryId успешно обновлены.")
    }

    private fun promptCategoryId(): UUID {
        return uuidOptionsPromptService.promptOptions(
            options = categoryRepository.categories.keys.toList(),
            prompt = "Выберите интересующую Вас категорию:"
        )!!
    }

    private fun promptNewName(currentName: String): String {
        print("Введите новое название категории (текущее: '${currentName}'. Оставьте пустым, если не хотите менять): ")
        var newName = readln().trim()
        if (newName.isEmpty()) {
            newName = currentName
        }
        return newName
    }

    private fun promptNewType(currentType: MoneyFlowDirection): MoneyFlowDirection {
        print("Введите новый тип категории (введите 'т', чтобы оставить текущий '${currentType}'): ")
        val input = readln().trim().lowercase()
        if (input == "т" || input == "current" || input == "оставить" || input == "о") {
            return currentType
        }

        val allTypes = MoneyFlowDirection.options
        val selectedWrapper = optionsPromptService.promptOptions(allTypes, "Выберите новый тип категории:")
        return selectedWrapper!!.type
    }

    @Service
    class ExecuteCommand(
        private val service: CategoryEditingService
    ): EditingService.Submenu {
        override fun execute(args: Unit) {
            service.promptIdAndEdit()
        }

        override val title = "Редактировать категорию"
    }
}