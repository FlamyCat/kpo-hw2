package com.flamycat.kpohw2.presentation.categories

import com.flamycat.kpohw2.repositories.CategoryRepository
import org.springframework.stereotype.Service

@Service
class AllCategoriesPresentationService(private val categoryRepository: CategoryRepository) {
    fun displayAllCategories() {
        println("Список всех категорий:")
        val categories = categoryRepository.categories.values
        if (categories.isNotEmpty()) {
            categories.forEach {
                println(it.format())
            }
        } else {
            println("Список категорий пуст")
        }
    }

    @Service
    class ExecuteCommand(
        private val service: AllCategoriesPresentationService
    ): CategoriesPresentationService.Submenu {
        override fun execute(args: Unit) {
            service.displayAllCategories()
        }

        override val title = "Все категории"
    }
}