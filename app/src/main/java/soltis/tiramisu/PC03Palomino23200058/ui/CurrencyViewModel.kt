package soltis.tiramisu.PC03Palomino23200058.ui

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import soltis.tiramisu.PC03Palomino23200058.data.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class CurrencyViewModel : ViewModel() {
    private val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.fastforex.io/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    var amount = mutableStateOf("1.0")
    var fromCurrency = mutableStateOf("USD")
    var toCurrency = mutableStateOf("PEN")
    var result = mutableStateOf("0.00")
    var isLoading = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)
    var rates = mutableStateOf<Map<String, Double>>(emptyMap())

    fun fetchRates() {
        if (fromCurrency.value.isBlank()) return
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            try {
                val response = apiService.getExchangeRates(fromCurrency.value.trim())
                rates.value = response.results
                calculateConversion()
            } catch (e: retrofit2.HttpException) {
                val errorBody = e.response()?.errorBody()?.string()
                errorMessage.value = "API Error: $errorBody"
            } catch (e: Exception) {
                errorMessage.value = "Error: ${e.localizedMessage}"
            } finally {
                isLoading.value = false
            }
        }
    }

    fun calculateConversion() {
        val input = amount.value.toDoubleOrNull()
        if (input == null) {
            result.value = "0.00"
            return
        }

        if (fromCurrency.value == toCurrency.value) {
            result.value = String.format("%.2f", input)
            return
        }

        val rate = rates.value[toCurrency.value]
        if (rate != null) {
            result.value = String.format("%.2f", input * rate)
        } else {
            result.value = "---"
        }
    }
}
