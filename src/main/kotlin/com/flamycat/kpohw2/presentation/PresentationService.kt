package com.flamycat.kpohw2.presentation

interface PresentationService<in Presented> {
    fun present(presented: Presented)
}