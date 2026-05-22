package com.example.busquedavuelosapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    // Guardar
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertFavorite(favorite: Favorite)


    // Eliminar
    @Delete
    suspend fun deleteFavorite(favorite: Favorite)


    // Ver favoritos
    @Query("""
        SELECT *
        FROM favorite
    """)
    fun getAllFavorites(): Flow<List<Favorite>>

    // Ver si existe
    @Query("""
        SELECT EXISTS(
            SELECT 1
            FROM favorite
            WHERE departure_code = :departureCode
            AND destination_code = :destinationCode
        )
    """)
    fun isFavorite(
        departureCode: String,
        destinationCode: String
    ): Flow<Boolean>
}