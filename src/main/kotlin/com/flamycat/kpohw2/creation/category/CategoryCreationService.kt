package com.flamycat.kpohw2.creation.category

import com.flamycat.kpohw2.creation.CreationService
import com.flamycat.kpohw2.model.MoneyFlowDirection
import com.flamycat.kpohw2.model.MoneyFlowDirectionOption
import com.flamycat.kpohw2.model.category.CategoryDetails
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.ui.OptionsPromptService
import org.springframework.stereotype.Service

@Service
class CategoryCreationService(
    private val categoryRepository: CategoryRepository,
    private val optionsPromptService: OptionsPromptService
) {

    fun promptDetailsAndCreate() {
        val name = promptName()
        val type = promptType()

        val details = CategoryDetails(type = type, name = name)
        categoryRepository.addCategory(details)

        println("Категория \"$name\" ($type) успешно создана.")
    }

    private fun promptName(): String {
        print("Введите название категории: ")
        var name = readln().trim()

        while (name.isEmpty()) {
            print("Название категории не может быть пустым. Попробуйте снова: ")
            name = readln().trim()
        }

        return name
    }

    private fun promptType(): MoneyFlowDirection {
        val allTypes = MoneyFlowDirection.entries.map { MoneyFlowDirectionOption(it) }
        val selectedWrapper = optionsPromptService.promptOptions(allTypes, "Выберите тип категории:")
        return selectedWrapper.type
    }

    class ExecuteCommand(
        private val service: CategoryCreationService
    ): CreationService.Submenu {
        override fun execute(args: Unit) {
            service.promptDetailsAndCreate()
        }

        override val title = "Добавить категорию"
    }
}