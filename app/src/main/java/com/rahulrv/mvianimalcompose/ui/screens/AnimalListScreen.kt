package com.rahulrv.mvianimalcompose.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import com.rahulrv.mvianimalcompose.model.Animal
import com.rahulrv.mvianimalcompose.ui.components.AstryxAnimalItem
import com.rahulrv.mvianimalcompose.ui.components.AstryxEmptyState
import com.rahulrv.mvianimalcompose.ui.components.AstryxErrorState
import com.rahulrv.mvianimalcompose.ui.components.AstryxLoadingState
import com.rahulrv.mvianimalcompose.ui.components.AstryxSectionHeader
import com.rahulrv.mvianimalcompose.view.AnimalUiState
import com.rahulrv.mvianimalcompose.view.MainViewModel

/**
 * Animal List Screen - Material Design 3
 *
 * M3 Components used:
 * - LargeTopAppBar with scroll behavior (M3 recommended for list screens)
 * - Scaffold with M3 colorScheme
 * - ElevatedCard for animal items
 * - M3 Typography and Shapes
 * - Nested scroll connection for collapsing app bar
 *
 * Architecture:
 * - MVVM with StateFlow
 * - Auto-loads on init (no fetch button)
 * - Handles Loading/Success/Error/Empty with M3 state views
 * - Click navigates to detail screen
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimalListScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier,
    onAnimalClick: (Animal) -> Unit = { viewModel.selectAnimal(it) }
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(
        rememberTopAppBarState()
    )

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            LargeTopAppBar(
                title = {
                    Text(
                        text = "Animals",
                        style = MaterialTheme.typography.headlineLarge
                    )
                },
                subtitle = {
                    Text(
                        text = when (uiState) {
                            is AnimalUiState.Success -> "${(uiState as AnimalUiState.Success).animals.size} species found"
                            is AnimalUiState.Loading -> "Loading wildlife..."
                            is AnimalUiState.Error -> "Failed to load"
                            is AnimalUiState.Empty -> "No animals"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Filled.Favorite,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                },
                actions = {
                    IconButton(onClick = { viewModel.refresh() }) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = "Refresh"
                        )
                    }
                },
                scrollBehavior = scrollBehavior,
                colors = TopAppBarDefaults.largeTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (val state = uiState) {
                is AnimalUiState.Loading -> {
                    AstryxLoadingState(message = "Loading amazing animals...")
                }
                is AnimalUiState.Success -> {
                    AnimalContent(
                        animals = state.animals,
                        onAnimalClick = onAnimalClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                is AnimalUiState.Error -> {
                    AstryxErrorState(
                        message = state.message,
                        onRetry = { viewModel.retry() }
                    )
                }
                is AnimalUiState.Empty -> {
                    AstryxEmptyState()
                }
            }
        }
    }
}

@Composable
private fun AnimalContent(
    animals: List<Animal>,
    onAnimalClick: (Animal) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 8.dp,
            bottom = 88.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            AstryxSectionHeader(
                title = "All Animals",
                count = animals.size,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        itemsIndexed(
            items = animals,
            key = { _, animal -> animal.name + animal.location }
        ) { index, animal ->
            AstryxAnimalItem(
                animal = animal,
                index = index,
                onClick = onAnimalClick
            )
        }
    }
}

/**
 * M3 LargeTopAppBar title extension that supports subtitle - helper
 * Since LargeTopAppBar in M3 1.2 doesn't have subtitle param, we create wrapper
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LargeTopAppBar(
    title: @Composable () -> Unit,
    subtitle: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    navigationIcon: @Composable () -> Unit = {},
    actions: @Composable () -> Unit = {},
    scrollBehavior: androidx.compose.material3.TopAppBarScrollBehavior? = null,
    colors: androidx.compose.material3.TopAppBarColors = TopAppBarDefaults.largeTopAppBarColors()
) {
    LargeTopAppBar(
        title = {
            androidx.compose.foundation.layout.Column {
                title()
                subtitle()
            }
        },
        modifier = modifier,
        navigationIcon = navigationIcon,
        actions = { actions() },
        scrollBehavior = scrollBehavior,
        colors = colors
    )
}
