package cl.duoc.kivo.data.local

import android.content.Context
import androidx.room.Room

object DatabaseProvider {
    private var db: KivoDatabase? = null

    fun init(context: Context) {
        if (db == null) {
            db = Room.databaseBuilder(
                context.applicationContext,
                KivoDatabase::class.java,
                "kivo_database"
            ).fallbackToDestructiveMigration()
                .build()
        }
    }

    fun getDatabase(): KivoDatabase {
        return db ?: throw IllegalStateException("DatabaseProvider not initialized. Call DatabaseProvider.init(context) in Application or MainActivity")
    }
}
