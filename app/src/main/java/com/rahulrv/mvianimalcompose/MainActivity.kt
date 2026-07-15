package com.rahulrv.mvianimalcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.rahulrv.mvianimalcompose.ui.screens.AnimalDetailScreen
import com.rahulrv.mvianimalcompose.ui.screens.AnimalListScreen
import com.rahulrv.mvianimalcompose.ui.theme.MVIAnimalComposeTheme
import com.rahulrv.mvianimalcompose.view.MainViewModel

/**
 * MainActivity - Material Design 3 version
 *
 * Modern architecture:
 * - MVVM with StateFlow (ViewModel exposes uiState)
 * - No fetch button - auto loads on launch (init)
 * - Navigation via selectedAnimal StateFlow (single source of truth)
 * - Edge-to-edge with M3 dynamic color support
 * - M3 Theme: MVIAnimalComposeTheme with dynamicColor = true (Material You)
 * - Detail screen: high-res image + details below
 *
 * Material Design 3 checklist:
 * ✅ M3 Color system (light/dark + dynamic)
 * ✅ M3 Typography (15 styles)
 * ✅ M3 Shape (extraSmall to extraLarge)
 * ✅ M3 Components (Scaffold, LargeTopAppBar, ElevatedCard, FilledTonalCard, AssistChip)
 * ✅ M3 Motion via Compose defaults
 * ✅ Edge-to-edge, WindowInsets handled
 */

class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MVIAnimalComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val selectedAnimal by mainViewModel.selectedAnimal.collectAsState()

                    if (selectedAnimal != null) {
                        // Detail Screen - high res photo + details
                        AnimalDetailScreen(
                            animal = selectedAnimal!!,
                            onBack = {
                                mainViewModel.onBackFromDetail()
                            }
                        )
                    } else {
                        // List Screen - M3 LargeTopAppBar + LazyColumn cards
                        AnimalListScreen(
                            viewModel = mainViewModel,
                            onAnimalClick = { animal ->
                                mainViewModel.selectAnimal(animal)
                            }
                        )
                    }
                }
            }
        }

        // Handle system back press for detail screen
        onBackPressedDispatcher.addCallback(this, object : androidx.activity.OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (mainViewModel.selectedAnimal.value != null) {
                    mainViewModel.onBackFromDetail()
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }
}
