package com.meray.doseia.navigation

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.meray.doseia.presentation.customers.CustomersScreen
import com.meray.doseia.presentation.jobs.JobsScreen


@Composable
internal fun DoseiaNavDisplay() {

    val navState = rememberDoseiaNavigationState()


    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            DoseiaBottomBar(
                selectedTab = navState.selectedTab,
                // Equivalent to { destination -> navState.selectTab(destination) }.
                // The bottom bar supplies the destination when a tab is clicked.
                onTabSelected = navState::selectTab
            )

        }
    ) { innerPadding ->
        NavDisplay(
            backStack = navState.backStack,
            modifier = Modifier.padding(innerPadding),
            onBack = navState::goBack,
            entryProvider = entryProvider {
                entry<Customers> {
                    CustomersScreen(
                        modifier = Modifier,
                        onCustomerClick = { customerId ->
                            // Convert the customer ID (String) to a navigation key.
                           navState.navigateTo(CustomerJobs(customerId))
                        }
                    )
                }
                entry<CustomerJobs> { destination ->
                    JobsScreen(
                        modifier = Modifier,
                        customerId = destination.customerId,
                        // Equivalent to { navState.goBack() }.
                        onBack = navState::goBack
                    )
                }
                entry<AllJobs> { jobs ->
                    JobsScreen(
                        modifier = Modifier,
                        onBack = {},
                        customerId = null

                    )
                }
                entry<Machines> { Text("Machines") }
                entry<Management>{ Text("Management Master details screen") }
            },
            transitionSpec = {
                slideInHorizontally(initialOffsetX = { it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { -it })
            },
            popTransitionSpec = {
                slideInHorizontally(initialOffsetX = { -it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { it })
            },
            predictivePopTransitionSpec = {
                slideInHorizontally(initialOffsetX = { -it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { it })
            }
        )

    }
}

