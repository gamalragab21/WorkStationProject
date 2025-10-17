package net.workSation.workstationexampleapp.ui.activites

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import net.workSation.workstationexampleapp.app.navigation.PetFinderApp
import net.workSation.workstationexampleapp.ui.theme.PetFinderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PetFinderTheme {
                PetFinderApp()
            }
        }
    }
}