package com.example.fittwin.ui.wardrobe

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.fittwin.ui.components.GarmentCard
import com.example.fittwin.ui.theme.Spacing

@Composable
fun WardrobeScreen(onOpenFittingRoom: () -> Unit) {
    Column(
        modifier =
            Modifier
                .verticalScroll(rememberScrollState())
                .padding(Spacing.large),
        verticalArrangement = Arrangement.spacedBy(Spacing.medium),
    ) {
        Text("Prendas de ejemplo", style = MaterialTheme.typography.headlineMedium)

        sampleGarments.forEach { garment ->
            GarmentCard(garment = garment)
        }

        Button(onClick = onOpenFittingRoom) {
            Text("Ver conjunto en el probador")
        }
    }
}
