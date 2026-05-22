package com.example.busquedavuelosapp.data

import kotlinx.coroutines.flow.Flow

class FlightRepository(
    private val airportDao: AirportDao,
    private val favoriteDao: FavoriteDao
) {

    // BUSCAR AEROPUERTOS (AUTOCOMPLETADO)
    fun searchAirports(searchText: String): Flow<List<Airport>> {

        return airportDao.searchAirports(searchText)
    }


    // OBTENER AEROPUERTO POR IATA
    suspend fun getAirportByIata(iataCode: String): Airport {

        return airportDao.getAirportByIata(iataCode)
    }


    // OBTENER DESTINOS DISPONIBLES
    fun getDestinationAirports(
        departureCode: String
    ): Flow<List<Airport>> {

        return airportDao.getDestinationAirports(departureCode)
    }


    // OBTENER FAVORITOS
    fun getAllFavorites(): Flow<List<Favorite>> {

        return favoriteDao.getAllFavorites()
    }


    // GUARDAR FAVORITO
    suspend fun insertFavorite(favorite: Favorite) {

        favoriteDao.insertFavorite(favorite)
    }


    // ELIMINAR FAVORITO
    suspend fun deleteFavorite(favorite: Favorite) {

        favoriteDao.deleteFavorite(favorite)
    }


    // VERIFICAR SI ES FAVORITO
    fun isFavorite(
        departureCode: String,
        destinationCode: String
    ): Flow<Boolean> {

        return favoriteDao.isFavorite(
            departureCode,
            destinationCode
        )
    }
}