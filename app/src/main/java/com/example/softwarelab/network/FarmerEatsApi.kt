package com.example.softwarelab.network

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import com.google.gson.GsonBuilder
data class AuthResponse(
    val success: String,
    val message: String,
    val token: String? = null
)

data class LoginRequest(
    val email: String,
    val password: String,
    val role: String = "farmer",
    val device_token: String = "0imfnc8mVLWwsAawjYr4Rx-Af50DDqtlx",
    val type: String = "email",
    val social_id: String = "0imfnc8mVLWwsAawjYr4Rx-Af50DDqtlx"
)

interface FarmerEatsApi {
    // FIX: Changed from api/login to user/login
    @POST("user/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @Multipart
    // FIX: Changed from api/register to user/register
    @POST("user/register")
    suspend fun register(
        @Part("full_name") fullName: RequestBody,
        @Part("email") email: RequestBody,
        @Part("phone") phone: RequestBody,
        @Part("password") password: RequestBody,
        @Part("role") role: RequestBody,
        @Part("business_name") businessName: RequestBody,
        @Part("informal_name") informalName: RequestBody,
        @Part("address") address: RequestBody,
        @Part("city") city: RequestBody,
        @Part("state") state: RequestBody,
        @Part("zip_code") zipCode: RequestBody,
        @Part registrationProof: MultipartBody.Part,
        @Part("business_hours") businessHours: RequestBody,
        @Part("device_token") deviceToken: RequestBody,
        @Part("type") type: RequestBody,
        @Part("social_id") socialId: RequestBody
    ): Response<AuthResponse>
}

object RetrofitClient {
    private const val BASE_URL = "https://sowlab.com/assignment/"

    // 1. Create a "lenient" Gson object
    private val gson = GsonBuilder()
        .setLenient()
        .create()

    val api: FarmerEatsApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            // 2. Feed the lenient Gson into the converter factory
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(FarmerEatsApi::class.java)
    }
}