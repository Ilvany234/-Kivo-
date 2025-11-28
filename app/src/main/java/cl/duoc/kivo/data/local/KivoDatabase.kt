package cl.duoc.kivo.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import cl.duoc.kivo.data.local.dao.FavoritoDao
import cl.duoc.kivo.data.local.dao.UserDao
import cl.duoc.kivo.data.local.entity.FavoritoEntity
import cl.duoc.kivo.data.local.entity.UserEntity

@Database(
    entities = [UserEntity::class, FavoritoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class KivoDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun favoritoDao(): FavoritoDao
}
