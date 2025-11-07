package com.flamycat.kpohw2.repositories

import com.flamycat.kpohw2.model.category.Category
import com.flamycat.kpohw2.model.category.CategoryDetails
import com.flamycat.kpohw2.model.category.CategoryFactory
import org.springframework.stereotype.Repository
import java.util.*

typealias CategoryTable = Map<UUID, Category>

@Repository
class CategoryRepository(
    private val categoryFactory: CategoryFactory
) {
    private val _categories = mutableMapOf<UUID, Category>()

    val categories: CategoryTable
        get() = _categories

    fun addCategory(categoryDetails: CategoryDetails) {
        val category = categoryFactory.create(categoryDetails)

        _categories[category.id] = category
    }

    fun deleteCategory(categoryId: UUID) {
        _categories.remove(categoryId)
    }

    /**
     * Перезаписать таблицу категорий
     */
    fun load(categories: CategoryTable) {
        categories.forEach { (categoryId, category) ->
            _categories[categoryId] = category
        }
    }

    fun updateCategory(categoryId: UUID, newCategoryDetails: CategoryDetails) {
        _categories[categoryId]?.let {
            it.details = newCategoryDetails
        }
    }
}
