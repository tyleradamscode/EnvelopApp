package com.jump.envelopapp.ui.budget

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jump.envelopapp.ui.components.EnvelopeList
import com.jump.envelopapp.ui.components.IncomeInput

@Composable
fun BudgetScreen(
    viewModel: BudgetViewModel = viewModel(),
    paddingValues: PaddingValues
) {
    val income = viewModel.totalIncome
    val envelopes = viewModel.envelopes

    Column(modifier = Modifier.padding(paddingValues).padding(16.dp)) {
        Text("Total Income: $${String.format("%.2f", income)}")

        Spacer(Modifier.height(16.dp))
        IncomeInput(onAdd = viewModel::addIncome)

        Spacer(Modifier.height(16.dp))
        Text("Envelopes")
        EnvelopeList(envelopes, viewModel::allocateToEnvelope, viewModel::spendFromEnvelope)
    }
}
