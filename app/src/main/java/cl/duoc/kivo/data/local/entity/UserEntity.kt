package cl.duoc.kivo.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val correo: String, // usamos correo como PK
    val nombre: String,
    val clave: String,
    val edad: String,
    val terminos: Boolean = false,
    val isLoggedIn: Boolean = false // para marcar sesión activa
)
