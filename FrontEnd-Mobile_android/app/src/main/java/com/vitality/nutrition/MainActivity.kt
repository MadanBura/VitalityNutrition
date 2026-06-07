package com.vitality.nutrition

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.ui.Modifier
import com.vitality.nutrition.ui.navigation.AppNavGraph
import com.vitality.nutrition.ui.theme.VitalityNutritionTheme
import dagger.hilt.android.AndroidEntryPoint

import javax.inject.Inject
import com.vitality.nutrition.data.AuthRepository

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    @Inject
    lateinit var authRepository: AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VitalityNutritionTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    AppNavGraph(authRepository = authRepository)
                }
            }
        }
    }
}
