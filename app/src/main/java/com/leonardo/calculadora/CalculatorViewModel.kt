package com.leonardo.calculadora

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CalculatorViewModel : ViewModel() {
    var displayText by mutableStateOf("0")
        private set

    private var operand1: Double? = null
    private var operator: String? = null
    private var isNewInput = true

    fun onDigitClick(digit: String) {
        if (isNewInput) {
            displayText = digit
            isNewInput = false
        } else {
            displayText = if (displayText == "0") digit else displayText + digit
        }
    }

    fun onOperatorClick(op: String) {
        operand1 = displayText.toDoubleOrNull()
        operator = op
        isNewInput = true
    }

    fun onEqualClick() {
        val operand2 = displayText.toDoubleOrNull()
        if (operand1 != null && operator != null && operand2 != null) {
            val result = when (operator) {
                "+" -> operand1!! + operand2
                "-" -> operand1!! - operand2
                "*" -> operand1!! * operand2
                "/" -> if (operand2 != 0.0) operand1!! / operand2 else Double.NaN
                else -> 0.0
            }
            displayText = if (result % 1 == 0.0) result.toInt().toString() else result.toString()
            operand1 = null
            operator = null
            isNewInput = true
        }
    }

    fun onClearClick() {
        displayText = "0"
        operand1 = null
        operator = null
        isNewInput = true
    }

    fun onBackspaceClick() {
        if (displayText.length > 1) {
            displayText = displayText.dropLast(1)
        } else {
            displayText = "0"
            isNewInput = true
        }
    }

    fun onDecimalClick() {
        if (!displayText.contains(".")) {
            if (isNewInput) {
                displayText = "0."
                isNewInput = false
            } else {
                displayText += "."
            }
        }
    }
}
