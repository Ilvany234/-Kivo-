package cl.duoc.kivo.network

import cl.duoc.kivo.model.dto.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // -------------------- LOGIN --------------------
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    // -------------------- REGISTER --------------------
    @POST("auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<RegisterResponse>

    // -------------------- RESEÑAS --------------------
    @GET("reviews")
    suspend fun getAllReviews(): Response<List<ReviewDto>>

    @POST("reviews")
    suspend fun publishReview(
        @Body request: ReviewRequest
    ): Response<ReviewDto>
}
