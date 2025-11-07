package com.flamycat.kpohw2.presentation.categories

import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.ui.UuidOptionsPromptService
import org.springframework.stereotype.Service
import java.util.*

@Service
class SpecificCategoryPresentationService(
    private val categoryRepository: CategoryRepository,
    private val uuidOptionsPromptService: UuidOptionsPromptService
) {
    fun displayCategoryDetails(categoryId: UUID) {
        val categoryDetails = categoryRepository.categories[categoryId]?.details ?: run {
            println("Категория с таким ID не найдена")
            return
        }

        println("Детали категории $categoryId:")
        println(categoryDetails.format())
    }

    fun promptIdAndShow() {
        displayCategoryDetails(
            uuidOptionsPromptService.promptOptions(
                options = categoryRepository.categories.keys.toList(),
                prompt = "Выберите интересующую Вас категорию:"
            )!!
        )
    }

    @Service
    class ExecutePromptAndShowCommand(
        private val service: SpecificCategoryPresentationService
    ): CategoriesPresentationService.Submenu {
        override fun execute(args: Unit) {
            service.promptIdAndShow()
        }

        override val title = "Посмотреть детали конкретной категории"
    }
}