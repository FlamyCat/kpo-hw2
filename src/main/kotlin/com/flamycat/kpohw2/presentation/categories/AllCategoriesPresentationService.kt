package com.flamycat.kpohw2.presentation.categories

import com.flamycat.kpohw2.commands.Command
import com.flamycat.kpohw2.repositories.CategoryRepository
import org.springframework.stereotype.Service

@Service
class AllCategoriesPresentationService(private val categoryRepository: CategoryRepository) {
    fun displayAllCategories() {
        println("Список всех категорий:")
        categoryRepository.categories.values.forEach {
            println(it.format())
        }
    }

    @Service
    class ExecuteCommand(
        private val service: AllCategoriesPresentationService
    ): Command<Unit, Unit>, CategoriesPresentationService.Submenu {
        override fun execute(args: Unit) {
            service.displayAllCategories()
        }

        override val title = "Все категории"
    }
}