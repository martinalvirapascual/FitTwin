package com.example.fittwin.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.fittwin.ui.theme.Spacing

@Composable
fun HomeScreen(
    onOpenWardrobe: () -> Unit,
    onOpenFittingRoom: () -> Unit,
) {
    Column(
        modifier = Modifier.padding(Spacing.large),
        verticalArrangement = Arrangement.spacedBy(Spacing.medium),
    ) {
        Text("Tu armario digital", style = MaterialTheme.typography.headlineMedium)
        Text("Organiza tu ropa y prueba conjuntos en tu armario digital.")

        Button(onClick = onOpenWardrobe) {
            Text("Mi armario")
        }

        OutlinedButton(onClick = onOpenFittingRoom) {
            Text("Probador")
        }
    }
}
