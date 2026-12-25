package com.meray.doseia.navigation

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey

private val topLevelTap = listOf(
    Customers to "Customers",
    AllJobs to "Jobs",
    Machines to "Machines",
    Management to "Management"
)

@Composable
internal fun DoseiaBottomBar(
    selectedTab : NavKey?,
    onTabSelected : (NavKey) -> Unit
){
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.05f),
        tonalElevation = 0.dp
    ) {
        topLevelTap.forEach { (destination, label)->
            NavigationBarItem(
                selected = selectedTab == destination,
                onClick = {onTabSelected(destination)},
                icon = { Text(label.take(1)) },
                label = {Text(label)}
            )
        }
    }
}