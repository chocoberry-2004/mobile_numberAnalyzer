package com.example.numberanalyzeroop

// NumberAnalyzer inherits from Analyzer AND implements Exportable
class NumberAnalyzer(private val number: Int) : Analyzer("Number Analyzer"), Exportable {

    // ==========================================
    // PROPERTIES
    // ==========================================
    val isEven: Boolean
        get() = number % 2 == 0

    val isPositive: Boolean
        get() = number > 0

    val isNegative: Boolean
        get() = number < 0

    val isZero: Boolean
        get() = number == 0

    // ==========================================
    // METHODS
    // ==========================================
    fun checkEvenOrOdd(): String {
        return if (isEven) "Even" else "Odd"
    }

    fun checkNumberType(): String {
        return when {
            isPositive -> "Positive"
            isNegative -> "Negative"
            else -> "Zero"
        }
    }

    fun getEvenNumbers(): String {
        if (number < 2) return "None"
        val result = StringBuilder()
        for (i in 2..number step 2) {
            result.append("$i ")
        }
        return result.toString().trim()
    }

    fun getCountdown(): String {
        if (number < 1) return "None"
        val result = StringBuilder()
        for (i in number downTo 1) {
            result.append("$i ")
        }
        return result.toString().trim()
    }

    fun getMultiplicationTable(): String {
        val result = StringBuilder()
        for (i in 1..10) {
            result.append("$number x $i = ${number * i}\n")
        }
        return result.toString().trim()
    }

    // ==========================================
    // OVERRIDDEN from Analyzer (Inheritance)
    // ==========================================
    override fun analyze(): String {
        return """
            🔹 Type: ${checkNumberType()}
            🔹 Even or Odd: ${checkEvenOrOdd()}
            
            📋 Even numbers up to $number:
            ${getEvenNumbers()}
            
            ⏱ Countdown from $number:
            ${getCountdown()}
            
            ✖ Multiplication Table:
            ${getMultiplicationTable()}
        """.trimIndent()
    }

    // ==========================================
    // IMPLEMENTED from Exportable (Interface)
    // ==========================================

    // Short summary — one line
    override fun getShortSummary(): String {
        return "$number is ${checkNumberType()} and ${checkEvenOrOdd()}"
    }

    // Detailed report — full analysis with header and footer
    override fun getDetailedReport(): String {
        return "${getHeader()}\n\n${analyze()}\n\n${getFooter()}"
    }
}