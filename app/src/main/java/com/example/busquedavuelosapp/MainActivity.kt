package com.example.busquedavuelosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.busquedavuelosapp.ui.screens.HomeScreen
import com.example.busquedavuelosapp.ui.theme.BusquedaVuelosAppTheme
import com.example.busquedavuelosapp.viewmodel.FlightViewModel
import com.example.busquedavuelosapp.viewmodel.FlightViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            val application = application as FlightApplication

            val viewModel: FlightViewModel = viewModel(
                factory = FlightViewModelFactory(
                    repository = application.repository,
                    userPreferencesRepository =
                        application.userPreferencesRepository
                )
            )

            BusquedaVuelosAppTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    HomeScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}