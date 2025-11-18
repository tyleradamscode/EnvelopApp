package com.jump.envelopapp.ui.budget

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.jump.envelopapp.domain.Envelope

class BudgetViewModel : ViewModel() {
    var totalIncome by mutableDoubleStateOf(0.0)
    var envelopes = mutableStateListOf(
        Envelope(1, "Groceries", 0.0),
        Envelope(2, "Rent", 0.0),
        Envelope(3, "Entertainment", 0.0)
    )

    fun addIncome(amount: Double) {
        totalIncome += amount
    }

    fun allocateToEnvelope(id: Int, amount: Double) {
        if (totalIncome >= amount) {
            totalIncome -= amount
            envelopes.find { it.id == id }?.apply { balance += amount }
        }
    }

    fun spendFromEnvelope(id: Int, amount: Double) {
        envelopes.find { it.id == id }?.apply {
            if (balance >= amount) balance -= amount
        }
    }
}
