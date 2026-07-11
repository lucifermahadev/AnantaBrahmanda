package com.brahmanda.ui.viewmodel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

// ============================================================
// 1. HOME VIEWMODEL
// ============================================================
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _userName = MutableStateFlow("Seeker")
    val userName: StateFlow<String> = _userName.asStateFlow()

    init {
        loadUserProfile()
    }

    private fun loadUserProfile() {
        auth.currentUser?.let { user ->
            val name = user.displayName
            _userName.value = if (!name.isNullOrBlank()) name else "Seeker"
        }
    }

    fun signOut() {
        auth.signOut()
    }
}

// ============================================================
// 2. AUTH VIEWMODEL
// ============================================================
sealed class AuthUiState {
    data object Idle : AuthUiState()
    data object Loading : AuthUiState()
    data class Success(val user: FirebaseUser, val isNewUser: Boolean = false) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
    data object LoggedOut : AuthUiState()
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : ViewModel() {

    private val TAG = "AuthViewModel"
    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init { checkCurrentUser() }

    fun resetState() {
        _uiState.value = AuthUiState.Idle
    }

    fun handleAuthError(errorMessage: String) {
        _uiState.value = AuthUiState.Error(errorMessage)
    }
    private fun checkCurrentUser() {
        auth.currentUser?.let { user ->
            _uiState.value = AuthUiState.Success(user, isNewUser = false)
        }
    }

    fun signUpWithEmail(name: String, email: String, pass: String) {
        if (name.isBlank() || email.isBlank() || pass.isBlank()) {
            _uiState.value = AuthUiState.Error("Please fill in all fields.")
            return
        }
        _uiState.value = AuthUiState.Loading
        auth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val user = auth.currentUser
                if (user != null) {
                    val profileUpdates = UserProfileChangeRequest.Builder().setDisplayName(name).build()
                    user.updateProfile(profileUpdates).addOnCompleteListener {
                        _uiState.value = AuthUiState.Success(user, isNewUser = true)
                        saveUserToFirestore(user, name)
                    }
                }
            } else {
                _uiState.value = AuthUiState.Error(task.exception?.localizedMessage ?: "Sign Up Failed")
            }
        }
    }

    fun signInWithEmail(email: String, pass: String) {
        if (email.isBlank() || pass.isBlank()) {
            _uiState.value = AuthUiState.Error("Email and Password required.")
            return
        }
        _uiState.value = AuthUiState.Loading
        auth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                task.result.user?.let { user ->
                    _uiState.value = AuthUiState.Success(user)
                    saveUserToFirestore(user, user.displayName ?: "User")
                }
            } else {
                _uiState.value = AuthUiState.Error(task.exception?.localizedMessage ?: "Login Failed")
            }
        }
    }

    fun signInWithGoogle(idToken: String) {
        _uiState.value = AuthUiState.Loading
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credential).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val user = auth.currentUser
                val isNew = task.result?.additionalUserInfo?.isNewUser ?: false
                if (user != null) {
                    _uiState.value = AuthUiState.Success(user, isNew)
                    saveUserToFirestore(user, user.displayName ?: "Google User")
                }
            } else {
                _uiState.value = AuthUiState.Error("Google Auth Error")
            }
        }
    }

    private fun saveUserToFirestore(user: FirebaseUser, name: String) {
        val userMap = hashMapOf(
            "uid" to user.uid,
            "name" to name,
            "email" to (user.email ?: ""),
            "lastLogin" to System.currentTimeMillis()
        )
        firestore.collection("users").document(user.uid).set(userMap, SetOptions.merge())
    }

    fun signOut() {
        auth.signOut()
        _uiState.value = AuthUiState.LoggedOut
    }
}
