package com.flamycat.kpohw2.deletion.categories

import com.flamycat.kpohw2.deletion.DeletionService
import com.flamycat.kpohw2.repositories.CategoryRepository
import com.flamycat.kpohw2.ui.promptUuid
import org.springframework.stereotype.Service

@Service
class CategoryDeletionService(
    private val categoryRepository: CategoryRepository
) {
    @Suppress("DuplicatedCode")
    fun promptIdAndDelete() {
        if (categoryRepository.categories.isEmpty()) {
            println("Список категорий пуст, нечего удалять")
            return
        }

        print("Введите ID интересующей Вас категории: ")
        val categoryId = promptUuid()
        val category = categoryRepository.categories[categoryId]
        if (category != null) {
            categoryRepository.deleteCategory(categoryId)
            println("Категория с ID $categoryId успешно удалена.")
        } else {
            println("Категория с ID $categoryId не найдена.")
        }
    }

    @Service
    class ExecuteCommand(
        private val service: CategoryDeletionService
    ): DeletionService.Submenu {
        override fun execute(args: Unit) {
            service.promptIdAndDelete()
        }

        override val title = "Удалить категорию"
    }
}