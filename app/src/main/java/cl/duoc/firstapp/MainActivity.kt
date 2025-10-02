package cl.duoc.firstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.firstapp.ui.HomeScreen

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm = viewModel<cl.duoc.firstapp.ui.HomeViewModel>()

            HomeScreen(
                onPrimaryAction = { vm.inc() },
                onSecondaryAction = { /* TODO: navegar o mostrar snackbar */ }
            )
        }
    }
}