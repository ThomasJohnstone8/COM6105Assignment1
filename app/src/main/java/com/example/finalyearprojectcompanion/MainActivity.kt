package com.example.finalyearprojectcompanion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.finalyearprojectcompanion.ui.navigation.CompanionNavigation
import com.example.finalyearprojectcompanion.ui.theme.FinalYearProjectCompanionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FinalYearProjectCompanionTheme {
                CompanionNavigation()
            }
        }
    }
}
