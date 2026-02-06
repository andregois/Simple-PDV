package com.aygo.mypdvcielo.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aygo.mypdvcielo.domain.model.PaymentState

@Composable
fun PaymentStateOverlay(state: PaymentState, onClose: () -> Unit) {
    when (state) {
        PaymentState.Idle -> Unit

        PaymentState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Card {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                        Spacer(Modifier.height(16.dp))
                        Text("Processando pagamento…")
                    }
                }
            }
        }

        PaymentState.Success -> {
            StatusDialog(
                text = "Pagamento realizado com sucesso 🎉", onClose
            )
        }

        is PaymentState.Error -> {
            StatusDialog(
                text = state.message, onClose
            )
        }

        PaymentState.Cancelled -> {
            StatusDialog(
                text = "Pagamento cancelado", onClose
            )
        }
    }
}