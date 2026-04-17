package com.krental.focustimeryt.presentation

import android.R.attr.label
import android.R.attr.text
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.ui.Modifier
//import com.krental.focustimeryt.presentation.home.HomeScreen
import com.krental.focustimeryt.presentation.theme.FocusTimerYTTheme
import com.krental.focustimeryt.presentation.components.AutoResizedText
import com.krental.focustimeryt.presentation.components.InformationItem
import com.krental.focustimeryt.presentation.home.HomeScreen

//import dagger.hilt.android.AndroidEntryPoint

//@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    // Anotación para usar la API experimental de tamaño de pantalla en Material3
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val windowSize = calculateWindowSizeClass(this)
            FocusTimerYTTheme(
                // Especificamos el tamaño de la pantalla para que se adapte a tablet
                windowSize = windowSize.widthSizeClass
            ) {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    HomeScreen()
                }
            }
        }
    }
}