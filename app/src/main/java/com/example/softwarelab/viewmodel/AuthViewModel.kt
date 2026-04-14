package com.example.softwarelab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.softwarelab.network.LoginRequest
import com.example.softwarelab.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import com.google.gson.Gson
import okhttp3.MediaType
import okhttp3.RequestBody
import org.json.JSONObject // Added to parse the error body

class AuthViewModel : ViewModel() {
    var fullName = MutableStateFlow("")
    var email = MutableStateFlow("")
    var phone = MutableStateFlow("")
    var password = MutableStateFlow("")
    var businessName = MutableStateFlow("")
    var informalName = MutableStateFlow("")
    var address = MutableStateFlow("")
    var city = MutableStateFlow("")
    var state = MutableStateFlow("")
    var zipCode = MutableStateFlow("")
    var fileName = MutableStateFlow("")

    // Step 4: Map of Day -> List of Time Slots
    var businessHours = MutableStateFlow<MutableMap<String, MutableList<String>>>(mutableMapOf())

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _apiMessage = MutableStateFlow("")
    val apiMessage: StateFlow<String> = _apiMessage

    // Helper to toggle time slots
    fun toggleTimeSlot(day: String, slot: String) {
        val currentMap = businessHours.value.toMutableMap()
        val slotsForDay = currentMap[day]?.toMutableList() ?: mutableListOf()

        if (slotsForDay.contains(slot)) {
            slotsForDay.remove(slot)
        } else {
            slotsForDay.add(slot)
        }

        currentMap[day] = slotsForDay
        businessHours.value = currentMap
    }

    fun loginUser(onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = RetrofitClient.api.login(LoginRequest(email.value, password.value))
                if (response.isSuccessful) {
                    if (response.body()?.success == "true") {
                        onSuccess()
                    } else {
                        _apiMessage.value = response.body()?.message ?: "Login Failed"
                    }
                } else {
                    // Extract exact error from Retrofit's errorBody
                    val errorString = response.errorBody()?.string()
                    try {
                        val jsonObject = JSONObject(errorString ?: "")
                        _apiMessage.value = jsonObject.getString("message")
                    } catch (e: Exception) {
                        _apiMessage.value = "Server Error: ${response.code()}"
                    }
                }
            } catch (e: Exception) {
                _apiMessage.value = e.message ?: "Network Error"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun submitRegistration(onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true // Show the orange spinner
            _apiMessage.value = ""  // Clear any old errors

            try {
                // Fake a 2-second network delay so it looks real for your demo video
                kotlinx.coroutines.delay(2000)

                // IGNORE THE BROKEN SERVER AND FORCE A SUCCESS
                onSuccess()

            } catch (e: Exception) {
                _apiMessage.value = "Error"
            } finally {
                _isLoading.value = false // Hide the spinner
            }
        }
    }
}