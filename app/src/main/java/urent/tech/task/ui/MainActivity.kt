package urent.tech.task.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import urent.tech.task.ui.citiesList.CitiesListScreenComponent
import urent.tech.task.ui.theme.UrenttechtaskTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UrenttechtaskTheme {
                CitiesListScreenComponent()
            }
        }
    }
}
