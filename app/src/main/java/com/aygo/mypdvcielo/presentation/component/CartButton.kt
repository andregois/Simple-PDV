package com.aygo.mypdvcielo.presentation.component

import androidx.compose.foundation.layout.offset
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CartButton(size: Int, onCartClick: () -> Unit) {
    FloatingActionButton(onClick = onCartClick) {
        BadgedBox(
            badge = {
                if (size > 0) {
                    Badge(
                        modifier = Modifier.offset(x = 10.dp, y = (-10).dp)
                    ) {
                        Text(text = size.toString())
                    }
                }
            }
        ) {
            Icon(Icons.Filled.ShoppingCart, contentDescription = "Carrinho")
        }
    }
}