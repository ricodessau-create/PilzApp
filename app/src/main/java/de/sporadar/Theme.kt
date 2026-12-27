package de.sporadar

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object Farben {
    val Wald = Color(0xFF080B18)
    val Karte = Color(0xFF101528)
    val Moos = Color(0xFF39A9FF)
    val Amber = Color(0xFFFFC861)
    val Schrift = Color(0xFFF4F6FF)
    val SchriftGedimmt = Color(0xFFA9B2CF)
    val Violett = Color(0xFFA855F7)
    val Cyan = Color(0xFF45E1FF)
    val Erfolg = Color(0xFF4ADE9C)
}

@Composable
fun SporadarTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Farben.Moos,
            onPrimary = Farben.Wald,
            secondary = Farben.Violett,
            background = Farben.Wald,
            surface = Farben.Karte,
            onSurface = Farben.Schrift
        ),
        content = content
    )
}

// Dunkler Andromeda-Look für die Google-Karte
val KartenStil = """
[
  {"elementType":"geometry","stylers":[{"color":"#0c1122"}]},
  {"elementType":"labels.text.fill","stylers":[{"color":"#8b96ba"}]},
  {"elementType":"labels.text.stroke","stylers":[{"color":"#080b18"}]},
  {"featureType":"poi","elementType":"labels","stylers":[{"visibility":"off"}]},
  {"featureType":"poi.park","elementType":"geometry","stylers":[{"color":"#171c3d"}]},
  {"featureType":"landscape.natural","elementType":"geometry","stylers":[{"color":"#10162c"}]},
  {"featureType":"road","elementType":"geometry","stylers":[{"color":"#232c4a"}]},
  {"featureType":"road","elementType":"labels","stylers":[{"visibility":"off"}]},
  {"featureType":"transit","stylers":[{"visibility":"off"}]},
  {"featureType":"water","elementType":"geometry","stylers":[{"color":"#0a1a35"}]}
]
"""
