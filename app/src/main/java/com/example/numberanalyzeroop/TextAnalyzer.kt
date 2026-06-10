package com.example.numberanalyzeroop

// TextAnalyzer inherits from Analyzer AND implements Exportable
class TextAnalyzer(private val text: String) : Analyzer("Text Analyzer"), Exportable {

    // ==========================================
    // PROPERTIES
    // ==========================================
    val characterCount: Int
        get() = text.length

    val wordCount: Int
        get() = if (text.isEmpty()) 0 else text.split(" ").size

    val isNotEmpty: Boolean
        get() = text.isNotEmpty()

    val isAllUpperCase: Boolean
        get() = text == text.uppercase() && text.isNotEmpty()

    val reversed: String
        get() = text.reversed()

    // ==========================================
    // OVERRIDDEN from Analyzer (Inheritance)
    // ==========================================
    override fun analyze(): String {
        return """
            🔹 Characters: $characterCount
            🔹 Words: $wordCount
            🔹 Is not empty: $isNotEmpty
            🔹 Is all uppercase: $isAllUpperCase
            🔹 Reversed: $reversed
        """.trimIndent()
    }

    // ==========================================
    // IMPLEMENTED from Exportable (Interface)
    // ==========================================

    // Short summary — one line
    override fun getShortSummary(): String {
        return "\"$text\" has $characterCount characters and $wordCount words"
    }

    // Detailed report — full analysis with header and footer
    override fun getDetailedReport(): String {
        return "${getHeader()}\n\n${analyze()}\n\n${getFooter()}"
    }
}