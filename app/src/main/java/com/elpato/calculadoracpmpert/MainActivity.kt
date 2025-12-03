package com.elpato.calculadoracpmpert

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.runtime.Composable
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import com.google.accompanist.navigation.animation.rememberAnimatedNavController
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import com.elpato.calculadoracpmpert.CPM.CPMDatos
import com.elpato.calculadoracpmpert.CPM.CPMTablaDatos
import com.elpato.calculadoracpmpert.ui.theme.CalculadoraCPMPERTTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraCPMPERTTheme {
                AppNav()
            }
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AppNav() {
    val navController = rememberAnimatedNavController()

    AnimatedNavHost(
        navController = navController,
        startDestination = "datosCPM",
        enterTransition = { fadeIn() },
        exitTransition = { fadeOut() }
    ) {
        composable("datosCPM") { CPMDatos(navController) }
        composable("tablaCPM") { CPMTablaDatos(navController) }
    }
}

