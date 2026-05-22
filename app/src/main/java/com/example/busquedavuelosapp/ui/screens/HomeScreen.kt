package com.example.busquedavuelosapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.busquedavuelosapp.data.Airport
import com.example.busquedavuelosapp.data.Favorite
import com.example.busquedavuelosapp.viewmodel.FlightViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: FlightViewModel
) {

    val searchText by viewModel.searchText.collectAsState()

    val airportSuggestions by
    viewModel.airportSuggestions.collectAsState()

    val destinationAirports by
    viewModel.destinationAirports.collectAsState()

    val favorites by
    viewModel.favorites.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // SEARCH BAR
        OutlinedTextField(
            value = searchText,
            onValueChange = {
                viewModel.updateSearchText(it)
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("Buscar aeropuerto")
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))


        // FAVORITOS SI NO HAY BÚSQUEDA
        if (searchText.isBlank()) {

            Text(
                text = "Rutas favoritas",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {

                items(favorites) { favorite ->

                    FavoriteItem(favorite)
                }
            }
        }

        // RESULTADOS DE BÚSQUEDA
        else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                // AUTOCOMPLETADO
                items(airportSuggestions) { airport ->

                    AirportSuggestionItem(
                        airport = airport,
                        onClick = {
                            viewModel.selectAirport(airport)
                        }
                    )
                }

                // DESTINOS
                items(destinationAirports) { airport ->

                    DestinationItem(
                        departureCode = searchText,
                        airport = airport,
                        onFavoriteClick = {

                            viewModel.insertFavorite(
                                departureCode = searchText,
                                destinationCode = airport.iataCode
                            )
                        }
                    )
                }
            }
        }
    }
}


@Composable
fun AirportSuggestionItem(
    airport: Airport,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = airport.iataCode,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = airport.name
            )
        }
    }
}


@Composable
fun DestinationItem(
    departureCode: String,
    airport: Airport,
    onFavoriteClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Salida: $departureCode"
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Destino: ${airport.iataCode}"
            )

            Text(
                text = airport.name
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Guardar en favoritos",
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable {
                    onFavoriteClick()
                }
            )
        }
    }
}


@Composable
fun FavoriteItem(
    favorite: Favorite
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Salida: ${favorite.departureCode}"
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Destino: ${favorite.destinationCode}"
            )
        }
    }
}