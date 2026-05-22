package com.example.busquedavuelosapp

import android.app.Application
import androidx.room.Room
import com.example.busquedavuelosapp.data.FlightDatabase
import com.example.busquedavuelosapp.data.FlightRepository
import com.example.busquedavuelosapp.data.UserPreferencesRepository

class FlightApplication : Application() {

    // ROOM DATABASE
    val database by lazy {

        Room.databaseBuilder(
            applicationContext,
            FlightDatabase::class.java,
            "flight_search.db"
        )
            // CARGAR DB DESDE assets/
            .createFromAsset("flight_search.db")
            .fallbackToDestructiveMigration()
            .build()
    }

    // REPOSITORY
    val repository by lazy {

        FlightRepository(
            airportDao = database.airportDao(),
            favoriteDao = database.favoriteDao()
        )
    }

    // DATASTORE
    val userPreferencesRepository by lazy {

        UserPreferencesRepository(applicationContext)
    }
}