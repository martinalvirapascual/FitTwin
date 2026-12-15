package com.example.fittwin.ui.wardrobe

data class Garment(
    val name: String,
    val category: String,
    val color: String,
)

val sampleGarments =
    listOf(
        Garment(name = "Bomber crema", category = "Chaqueta", color = "Crema"),
        Garment(name = "Pantalón recto", category = "Pantalón", color = "Negro"),
    )
