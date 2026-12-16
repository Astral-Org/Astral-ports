//! Port of the desktop main dashboard (`ui/root.rs` + the JavaClientView
//! header content of `client/java/mod.rs`): welcome header, account card and
//! the two primary actions ("Create an instance", "Import from launcher").
//!
//! The desktop launcher still stubs the actual instance install/download
//! pipeline (source/src/launcher/* are placeholders), so the Android port
//! mirrors that state honestly: actions show a "coming soon" notice.

package org.astralorg.dayzmc.ui.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.astralorg.dayzmc.R
import org.astralorg.dayzmc.data.Sessions
import org.astralorg.dayzmc.data.loadSettings
import org.astralorg.dayzmc.ui.components.M3Pill
import org.astralorg.dayzmc.ui.components.SectionLabel

@Composable
fun DashboardRoute() {
    val ctx = LocalContext.current
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val settings = remember { loadSettings(ctx) }
    val username = remember { Sessions.activeUsername(ctx) ?: "Player" }
    val uuid = remember { Sessions.loadOrInitStoredSession(ctx).sessionId.loggedin.uuid }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // -- Header: launcher icon + welcome -------------------------------
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Image(
                    painter = painterResource(R.mipmap.ic_launcher),
                    contentDescription = "DayzMC",
                    modifier = Modifier.size(64.dp),
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Welcome to DayzMC",
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.headlineMedium,
                    )
                    Text(
                        text = "Ready to start playing?",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }

            // -- Primary action -------------------------------------------------
            Button(
                onClick = {
                    scope.launch {
                        snackbar.showSnackbar(
                            "Instance creation is coming to the Android port soon.",
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    text = "  Create an instance",
                    style = MaterialTheme.typography.titleMedium,
                )
            }

            // -- Account card -----------------------------------------------------
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    SectionLabel("Account")
                    Text(
                        text = username,
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.titleMedium,
                    )
                    if (uuid.isNotBlank()) {
                        Text(
                            text = uuid,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                    Text(
                        text = "Engine: ${settings.engine ?: "not selected"} · v0.1.0-android",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }

            // -- Import section ---------------------------------------------------
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionLabel("Escaping another launcher?")
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    M3Pill(
                        label = "Import from launcher",
                        icon = Icons.Filled.Download,
                        onClick = {
                            scope.launch {
                                snackbar.showSnackbar(
                                    "Launcher import is coming to the Android port soon.",
                                )
                            }
                        },
                    )
                }
            }
        }
    }
    }
}
