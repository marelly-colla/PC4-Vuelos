package com.example.busquedavuelosapp.data

import androidx.room.Dao
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AirportDao {
    // Autocompletar por nombre y codigo IATA
    @Query("""
        SELECT * FROM airport
        WHERE name LIKE '%' || :searchText || '%' 
        OR iata_code LIKE '%' || :searchText || '%'
        ORDER BY passengers DESC
    """)
    fun searchAirports(searchText: String): Flow<List<Airport>>

    @Query("""
        SELECT * FROM airport
        WHERE iata_code = :iataCode
        LIMIT 1
    """)
    suspend fun getAirportByIata(iataCode: String): Airport

    // Destinos
    @Query("""
        SELECT * FROM airport
        WHERE iata_code != :departureCode
        ORDER BY passengers DESC
    """)
    fun getDestinationAirports(
        departureCode: String
    ): Flow<List<Airport>>
}