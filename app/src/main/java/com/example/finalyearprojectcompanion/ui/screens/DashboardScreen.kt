package com.example.finalyearprojectcompanion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.finalyearprojectcompanion.ui.theme.CompanionBackground
import com.example.finalyearprojectcompanion.ui.theme.CompanionCard
import com.example.finalyearprojectcompanion.ui.theme.FinalYearProjectCompanionTheme

@Composable
fun DashboardScreen(
    onHomeClick: () -> Unit = {},
    onProjectClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    Scaffold(
        containerColor = CompanionBackground,
        bottomBar = {
            CompanionBottomBar(
                selected = "Home",
                onHomeClick = onHomeClick,
                onProjectClick = onProjectClick,
                onSettingsClick = onSettingsClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CompanionBackground)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 18.dp)
        ) {
            Spacer(modifier = Modifier.size(8.dp))

            Text(
                text = "Project Dashboard",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "Your project at a glance",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF5F6675)
            )

            Spacer(modifier = Modifier.height(22.dp))

            DashboardCard(
                label = "PROJECT STATUS",
                title = "In progress",
                detail = "Current stage: Model development"
            )
            DashboardCard(
                label = "NEXT DEADLINE",
                title = "Model evaluation",
                detail = "Due: 18 March 2027"
            )
            DashboardCard(
                label = "PROGRESS",
                title = "65% complete",
                detail = "13 of 20 tasks completed"
            )
            DashboardCard(
                label = "UPCOMING",
                title = "Supervisor meeting",
                detail = "Thursday · 10:30 AM"
            )
        }
    }
}

@Composable
private fun DashboardCard(
    label: String,
    title: String,
    detail: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = CompanionCard)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF596273)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = detail,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF4F5868)
            )
        }
    }
}

@Composable
internal fun CompanionBottomBar(
    selected: String,
    onHomeClick: () -> Unit,
    onProjectClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(CompanionBackground)
            .navigationBarsPadding()
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        BottomBarButton(
            text = "Home",
            selected = selected == "Home",
            modifier = Modifier.weight(1f),
            onClick = onHomeClick
        )
        BottomBarButton(
            text = "Project",
            selected = selected == "Project",
            modifier = Modifier.weight(1f),
            onClick = onProjectClick
        )
        BottomBarButton(
            text = "Settings",
            selected = selected == "Settings",
            modifier = Modifier.weight(1f),
            onClick = onSettingsClick
        )
    }
}

@Composable
private fun BottomBarButton(
    text: String,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    androidx.compose.material3.TextButton(
        onClick = onClick,
        modifier = modifier
            .height(56.dp),
        shape = RoundedCornerShape(8.dp),
        colors = androidx.compose.material3.ButtonDefaults.textButtonColors(
            containerColor = if (selected) Color(0xFFD3DFF5) else Color(0xFFE2E9F8),
            contentColor = Color(0xFF202635)
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
}

@Preview(showBackground = true, widthDp = 402, heightDp = 874)
@Composable
private fun DashboardScreenPreview() {
    FinalYearProjectCompanionTheme {
        DashboardScreen()
    }
}
