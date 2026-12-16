//! Port of desktop `ui/screens/mode_select/mod.rs` — "Select Mode", an M3
//! Expressive split-screen engine selector.
//!
//! State transition (Docs/routing/STARTUP_FLOW.md):
//!   choose engine -> save to settings.json -> set ENGINEPAGE_SELECTED=1 ->
//!   navigate to Main Dashboard.

package org.astralorg.dayzmc.ui.engine

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.outlined.Memory
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.astralorg.dayzmc.data.LauncherSettings
import org.astralorg.dayzmc.data.saveSettings
import org.astralorg.dayzmc.data.setEnginepageSelected
import org.astralorg.dayzmc.ui.theme.OnPrimaryContainer
import org.astralorg.dayzmc.ui.theme.OnRustContainer
import org.astralorg.dayzmc.ui.theme.PrimaryContainer
import org.astralorg.dayzmc.ui.theme.RustContainer

@Composable
fun EngineSelectRoute(onSelected: () -> Unit) {
    val ctx = LocalContext.current

    fun choose(engine: String) {
        saveSettings(ctx, LauncherSettings(engine = engine))
        setEnginepageSelected(ctx, true)
        onSelected()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "DazyMC · Select Engine",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelLarge,
                textAlign = TextAlign.Center,
            )
            Text(
                text = "Choose your runtime",
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // -- Rust Engine card ------------------------------------------------
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(300.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                ),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Memory,
                        contentDescription = "Rust Engine",
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(36.dp),
                    )
                    Text(
                        text = "Rust Engine",
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        text = "High-performance native Rust runtime. Instant startup, low memory footprint, Vulkan/wgpu rendering.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.weight(1f),
                    )
                    Button(
                        onClick = { choose("rust") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RustContainer,
                            contentColor = OnRustContainer,
                        ),
                    ) { Text("Choose Rust") }
                }
            }

            // -- Java Engine card ------------------------------------------------
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(300.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                ),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Coffee,
                        contentDescription = "Java Engine",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(36.dp),
                    )
                    Text(
                        text = "Java Engine",
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        text = "Official Minecraft: Java Edition runtime. Full compatibility with vanilla, Fabric, Forge, and mods.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.weight(1f),
                    )
                    Button(
                        onClick = { choose("java") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PrimaryContainer,
                            contentColor = OnPrimaryContainer,
                        ),
                    ) { Text("Choose Java") }
                }
            }
        }
    }
}
