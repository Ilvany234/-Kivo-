package cl.duoc.kivo.data.local.dao

import androidx.room.*
import cl.duoc.kivo.data.local.entity.FavoritoEntity

@Dao
interface FavoritoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorito(fav: FavoritoEntity)

    @Query("SELECT * FROM favoritos WHERE userCorreo = :correo")
    suspend fun getFavoritosForUser(correo: String): List<FavoritoEntity>

    @Query("DELETE FROM favoritos WHERE id = :id")
    suspend fun deleteFavoritoById(id: Int)
}
