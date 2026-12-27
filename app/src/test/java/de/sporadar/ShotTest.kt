package de.sporadar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.github.takahirom.roborazzi.captureRoboImage
import com.google.android.gms.maps.model.LatLng
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w400dp-h860dp-xhdpi")
class ShotTest {
    private fun shot(name: String, fund: Fund?) = captureRoboImage("../shots/$name.png") {
        SporadarTheme {
            Box(Modifier.fillMaxSize().background(Farben.Wald)) {
                KopfBereich(setOf("steinpilz"), Zeitraum.MONATE3, {}, {}, {}, Modifier.align(Alignment.TopCenter))
                Box(Modifier.align(Alignment.BottomCenter)) {
                    UnterKarte(12, false, null, null, Wetter(48.0, 22.0, 9.0, 12.4, 0.82f), fund, LatLng(51.8, 12.2), {})
                }
            }
        }
    }

    @Test fun start() = shot("start", null)

    @Test fun fund() = shot("fund", Fund("1", "steinpilz", 51.81, 12.22, "2026-10-01", null, null, true, false, "iNaturalist"))
}
