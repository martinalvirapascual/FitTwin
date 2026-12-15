package com.example.fittwin.ui.fittingroom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.fittwin.ui.components.GarmentCard
import com.example.fittwin.ui.theme.Spacing
import com.example.fittwin.ui.wardrobe.sampleGarments

@Composable
fun FittingRoomScreen(onOpenWardrobe: () -> Unit) {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(Spacing.large),
        verticalArrangement = Arrangement.spacedBy(Spacing.medium),
    ) {
        Text("Conjunto de ejemplo", style = MaterialTheme.typography.headlineSmall)
        sampleGarments.forEach { garment ->
            GarmentCard(garment = garment)
        }
        OutlinedButton(onClick = onOpenWardrobe) {
            Text("Ir a Mi armario")
        }
    }
}
