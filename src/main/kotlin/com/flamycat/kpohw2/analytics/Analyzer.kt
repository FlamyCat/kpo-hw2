package com.flamycat.kpohw2.analytics

import java.util.UUID

/**
 * Модуль анализа операций по счету.
 */
interface Analyzer<out T: Analyzer.Report> {
    /**
     * Составить отчет.
     * Возвращает `null`, если такого аккаунта в базе нет.
     */
    fun analyze(accountId: UUID): T?

    interface Report {
        val humanReadableDescription: String
    }
}