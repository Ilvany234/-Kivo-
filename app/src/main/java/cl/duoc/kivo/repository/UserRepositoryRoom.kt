package cl.duoc.kivo.repository

import cl.duoc.kivo.data.local.DatabaseProvider
import cl.duoc.kivo.data.local.entity.UserEntity

object UserRepositoryRoom {

    private val userDao = DatabaseProvider.getDatabase().userDao()

    suspend fun registerUser(entity: UserEntity) {
        userDao.insertOrUpdate(entity)
    }

    suspend fun existsUser(correo: String): Boolean {
        return userDao.getUserByCorreo(correo) != null
    }

    suspend fun validateLogin(correo: String, clave: String): Boolean {
        val user = userDao.getUserByCorreo(correo)
        return user != null && user.clave == clave
    }

    suspend fun setLoggedIn(correo: String) {
        userDao.logoutAllUsers()
        val user = userDao.getUserByCorreo(correo)
        if (user != null) {
            userDao.insertOrUpdate(user.copy(isLoggedIn = true))
        }
    }

    suspend fun logoutAll() {
        userDao.logoutAllUsers()
    }

    suspend fun getLoggedInUser(): UserEntity? {
        return userDao.getLoggedInUser()
    }

    suspend fun getUserByCorreo(correo: String): UserEntity? {
        return userDao.getUserByCorreo(correo)
    }
}
