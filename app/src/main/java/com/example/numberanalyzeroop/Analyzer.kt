package com.example.numberanalyzeroop

// Parent class — "open" means it CAN be inherited from
open class Analyzer(val title: String) {

    // Concrete method — all children inherit this as-is
    fun getHeader(): String {
        return "📊 $title"
    }

    // Open method — children CAN override this (but don't have to)
    open fun analyze(): String {
        return "Analysis not implemented"
    }

    // Concrete method — all children inherit this
    fun getFooter(): String {
        return "─────────────────────\nAnalysis complete."
    }
}