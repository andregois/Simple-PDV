package com.aygo.mypdvcielo.presentation.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SearchTextField(onSearchClicked: (String) -> Unit) {
    var text by remember() { mutableStateOf("") }
    Row(
        modifier = Modifier.padding(16.dp)
    )
    {
        OutlinedTextField(
            label = { Text("Pesquisar") },
            value = text,
            onValueChange = {
                text = it
            },
            shape = MaterialTheme.shapes.large,
            modifier = Modifier.weight(1f)
        )
        IconButton(
            onClick = { onSearchClicked(text) },
            modifier = Modifier
                .align(Alignment.CenterVertically)
        ) {
            Icon(Icons.Filled.Search, contentDescription = "Buscar")
        }
    }
}
