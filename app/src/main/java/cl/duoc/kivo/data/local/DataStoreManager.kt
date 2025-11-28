package cl.duoc.kivo.data.local

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import cl.duoc.kivo.model.SessionModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val DATASTORE_NAME = "kivo_datastore"

val Context.dataStore by preferencesDataStore(name = DATASTORE_NAME)

class DataStoreManager(private val context: Context) {

    private object Keys {
        val TOKEN = stringPreferencesKey("session_token")
        val USER_ID = intPreferencesKey("session_user_id")
        val EMAIL = stringPreferencesKey("session_email")
        val NOMBRE = stringPreferencesKey("session_nombre")
        val IS_LOGGED = booleanPreferencesKey("session_is_logged")
    }

    suspend fun guardarSesion(token: String, userId: Int, email: String, nombre: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.TOKEN] = token
            prefs[Keys.USER_ID] = userId
            prefs[Keys.EMAIL] = email
            prefs[Keys.NOMBRE] = nombre
            prefs[Keys.IS_LOGGED] = true
        }
    }

    val sessionFlow: Flow<SessionModel> = context.dataStore.data.map { prefs ->
        SessionModel(
            token = prefs[Keys.TOKEN] ?: "",
            userId = prefs[Keys.USER_ID] ?: -1,
            email = prefs[Keys.EMAIL] ?: "",
            nombre = prefs[Keys.NOMBRE] ?: "",
            isLogged = prefs[Keys.IS_LOGGED] ?: false
        )
    }

    suspend fun cerrarSesion() {
        context.dataStore.edit { it.clear() }
    }
}
