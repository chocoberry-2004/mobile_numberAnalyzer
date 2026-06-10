package com.example.numberanalyzeroop

// Interface = CONTRACT
// Any class that implements Exportable MUST have these two methods
interface Exportable {

    // Must provide a one-line summary
    fun getShortSummary(): String

    // Must provide a detailed report
    fun getDetailedReport(): String
}