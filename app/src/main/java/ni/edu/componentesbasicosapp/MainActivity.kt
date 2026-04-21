package ni.edu.componentesbasicosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import ni.edu.componentesbasicosapp.ui.AppScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var darkMode by remember { mutableStateOf(false) }

            AppScreen(
                darkMode = darkMode,
                onToggleTheme = { darkMode = !darkMode }
            )
        }
    }
}