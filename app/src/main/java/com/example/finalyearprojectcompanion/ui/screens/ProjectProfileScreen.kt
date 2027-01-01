package com.example.finalyearprojectcompanion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
fun ProjectProfileScreen(
    onHomeClick: () -> Unit = {},
    onProjectClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    Scaffold(
        containerColor = CompanionBackground,
        bottomBar = {
            CompanionBottomBar(
                selected = "Project",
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
                text = "Project Profile",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "Your project information",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF5F6675)
            )

            Spacer(modifier = Modifier.height(22.dp))

            ProfileCard(
                label = "PROJECT TITLE",
                title = "Stock Market Prediction",
                detail = "Machine learning using post-COVID data"
            )
            ProfileCard(
                label = "AIM",
                title = "Predict selected stock trends",
                detail = "Evaluate machine learning approaches"
            )
            ProfileCard(
                label = "OBJECTIVES",
                title = "Data · Train · Evaluate",
                detail = "Collect data, train models and compare results"
            )
            ProfileCard(
                label = "PROJECT DETAILS",
                title = "Start: September 2026",
                detail = "Expected completion: May 2027"
            )
        }
    }
}

@Composable
private fun ProfileCard(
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

@Preview(showBackground = true, widthDp = 402, heightDp = 874)
@Composable
private fun ProjectProfileScreenPreview() {
    FinalYearProjectCompanionTheme {
        ProjectProfileScreen()
    }
}
