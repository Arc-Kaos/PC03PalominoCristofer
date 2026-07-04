package soltis.tiramisu.PC03Palomino23200058.ui

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class AuthViewModel : ViewModel() {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    var email = mutableStateOf("")
    var password = mutableStateOf("")
    var isLoading = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)

    val isUserLoggedIn: Boolean
        get() = auth.currentUser != null

    fun login(onSuccess: () -> Unit) {
        val cleanEmail = email.value.trim()
        val cleanPassword = password.value.trim()

        if (cleanEmail.isEmpty() || cleanPassword.isEmpty()) {
            errorMessage.value = "Email and password cannot be empty"
            return
        }
        isLoading.value = true
        errorMessage.value = null
        auth.signInWithEmailAndPassword(cleanEmail, cleanPassword)
            .addOnCompleteListener { task ->
                isLoading.value = false
                if (task.isSuccessful) {
                    onSuccess()
                    clearInputs()
                } else {
                    errorMessage.value = task.exception?.message ?: "Login failed"
                }
            }
    }

    fun signUp(onSuccess: () -> Unit) {
        val cleanEmail = email.value.trim()
        val cleanPassword = password.value.trim()

        if (cleanEmail.isEmpty() || cleanPassword.isEmpty()) {
            errorMessage.value = "Email and password cannot be empty"
            return
        }
        isLoading.value = true
        errorMessage.value = null
        auth.createUserWithEmailAndPassword(cleanEmail, cleanPassword)
            .addOnCompleteListener { task ->
                isLoading.value = false
                if (task.isSuccessful) {
                    onSuccess()
                    clearInputs()
                } else {
                    errorMessage.value = task.exception?.message ?: "Sign up failed"
                }
            }
    }

    fun logout(onSuccess: () -> Unit) {
        auth.signOut()
        onSuccess()
    }

    fun clearInputs() {
        email.value = ""
        password.value = ""
        errorMessage.value = null
    }
}
