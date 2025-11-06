package com.flamycat.kpohw2.presentation.categories

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.repositories.CategoryRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class SpecificCategoryPresentationService(private val categoryRepository: CategoryRepository) {
    fun displayCategoryDetails(categoryId: UUID) {
        val categoryDetails = categoryRepository.categories[categoryId]?.details ?: run {
            println("Категория с таким ID не найдена")
            return
        }

        println("Детали категории $categoryId:")
        println(categoryDetails.format())
    }

    fun promptUuid(): UUID {
        print("Введите ID интересующей вас категории (в формате UUID): ")
        while (true) {
            try {
                return readln().let {
                    UUID.fromString(it)
                }
            } catch (_: IllegalArgumentException) {
                print("Введен невалидный UUID, попробуйте еще раз: ")
            }
        }
    }

    fun promptIdAndShow() {
        displayCategoryDetails(promptUuid())
    }

    class ExecutePromptAndShowCommand(
        private val service: SpecificCategoryPresentationService
    ): Command<Unit, Unit>, CategoriesPresentationService.Submenu {
        override fun execute(args: Unit) {
            service.promptIdAndShow()
        }

        override val title = "Посмотреть детали конкретной категории"
    }
}