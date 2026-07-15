package com.rahulrv.mvianimalcompose.ui.components

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Material Design 3 Card Components
 *
 * Migrated from Astryx Card to M3:
 * - ElevatedCard: Default card with elevation (M3 elevated)
 * - OutlinedCard: Card with outline (M3 outlined)
 * - FilledTonalCard: Filled variant (M3 filled tonal)
 *
 * M3 shape: medium = 12.dp, M3 elevation levels 0-5
 * Content padding: M3 uses 16.dp standard
 */

enum class AstryxCardVariant {
    Elevated, Outlined, Filled
}

@Composable
fun AstryxCard(
    modifier: Modifier = Modifier,
    variant: AstryxCardVariant = AstryxCardVariant.Elevated,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = MaterialTheme.shapes.medium

    when (variant) {
        AstryxCardVariant.Elevated -> {
            ElevatedCard(
                modifier = modifier.fillMaxWidth(),
                shape = shape,
                elevation = CardDefaults.elevatedCardElevation(
                    defaultElevation = 1.dp,
                    pressedElevation = 2.dp
                ),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                ),
                content = {
                    androidx.compose.foundation.layout.Column(
                        modifier = Modifier.padding(16.dp),
                        content = content
                    )
                }
            )
        }
        AstryxCardVariant.Outlined -> {
            OutlinedCard(
                modifier = modifier.fillMaxWidth(),
                shape = shape,
                colors = CardDefaults.outlinedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = CardDefaults.outlinedCardBorder(),
                content = {
                    androidx.compose.foundation.layout.Column(
                        modifier = Modifier.padding(16.dp),
                        content = content
                    )
                }
            )
        }
        AstryxCardVariant.Filled -> {
            Card(
                modifier = modifier.fillMaxWidth(),
                shape = shape,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                ),
                content = {
                    androidx.compose.foundation.layout.Column(
                        modifier = Modifier.padding(16.dp),
                        content = content
                    )
                }
            )
        }
    }
}

/**
 * M3 Surface Card - modern replacement for AstryxSurfaceCard
 * Uses M3 ElevatedCard with click support ready
 */
@Composable
fun AstryxSurfaceCard(
    modifier: Modifier = Modifier,
    showBorder: Boolean = false,
    content: @Composable () -> Unit
) {
    if (showBorder) {
        OutlinedCard(
            modifier = modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            content = { content() }
        )
    } else {
        Card(
            modifier = modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            content = { content() }
        )
    }
}

/**
 * New M3-native card components - preferred for new code
 */
@Composable
fun M3AnimalCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    if (onClick != null) {
        ElevatedCard(
            modifier = modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp),
            onClick = onClick,
            content = {
                androidx.compose.foundation.layout.Column(
                    modifier = Modifier.padding(0.dp),
                    content = content
                )
            }
        )
    } else {
        ElevatedCard(
            modifier = modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp),
            content = {
                androidx.compose.foundation.layout.Column(
                    modifier = Modifier.padding(0.dp),
                    content = content
                )
            }
        )
    }
}
