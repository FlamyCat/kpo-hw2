package com.flamycat.kpohw2.model.category

import org.springframework.stereotype.Service

@Service
class CategoryFactory {
    private fun validate(details: CategoryDetails) {
        require(details.name.isNotEmpty())
    }

    fun create(details: CategoryDetails): Category {
        validate(details)

        return Category(details)
    }
}