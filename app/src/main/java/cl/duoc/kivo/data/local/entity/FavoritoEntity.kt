package cl.duoc.kivo.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favoritos")
data class FavoritoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userCorreo: String,   // correo del usuario dueño del favorito
    val titulo: String,
    val descripcion: String
)
