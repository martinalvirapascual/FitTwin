package com.example.fittwin.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.fittwin.ui.theme.Spacing
import com.example.fittwin.ui.wardrobe.Garment

@Composable
fun GarmentCard(
    garment: Garment,
    modifier: Modifier = Modifier,
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(Spacing.medium)) {
            Text(garment.name, style = MaterialTheme.typography.titleMedium)
            Text("${garment.category} · ${garment.color}")
        }
    }
}
