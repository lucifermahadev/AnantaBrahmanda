package com.brahmanda.ui.screens.auth

import android.app.Activity
import android.content.Intent
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.brahmanda.R
import com.brahmanda.ui.viewmodel.AuthUiState
import com.brahmanda.ui.viewmodel.AuthViewModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException

// ==========================================
// 1. LOGIN SCREEN
// ==========================================

@Composable
fun LoginScreen(
    viewModel: AuthViewModel = hiltViewModel(),
    onLoginSuccess: () -> Unit,
    onNavigateToSignUp: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    // FIX: Safely handle state and reset it after success to prevent UI freezing
    LaunchedEffect(uiState) {
        when (uiState) {
            is AuthUiState.Success -> {
                onLoginSuccess()
                viewModel.resetState() // Clear the success state so it doesn't re-trigger
            }
            is AuthUiState.Error -> {
                // Keep the error visible
            }
            else -> {}
        }
    }

    // Google Sign-In Launcher
    val googleLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                val account = task.getResult(ApiException::class.java)
                account.idToken?.let { viewModel.signInWithGoogle(it) }
            } catch (e: ApiException) {
                Log.e("LoginScreen", "Google Sign-In failed", e)
                viewModel.handleAuthError("Google Sign-In failed: ${e.statusCode}")
            }
        }
    }

    // Prepare Google Intent
    val signInIntent = rememberGoogleSignInIntent()

    AuthLayout(
        title = "Welcome Back",
        subtitle = "Sign in to resume your cosmic journey.",
        footerPrompt = "New to Brahmanda?",
        footerAction = "Create Account",
        uiState = uiState,
        onGoogleClick = { googleLauncher.launch(signInIntent) },
        onFooterClick = onNavigateToSignUp
    ) {
        // --- EMAIL FIELD ---
        CosmicTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email Address",
            icon = Icons.Default.Email,
            keyboardType = KeyboardType.Email
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- PASSWORD FIELD ---
        CosmicTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            icon = Icons.Default.Lock,
            keyboardType = KeyboardType.Password,
            isPassword = true,
            isPasswordVisible = passwordVisible,
            onPasswordToggle = { passwordVisible = !passwordVisible },
            imeAction = ImeAction.Done
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- LOGIN BUTTON ---
        CosmicButton(
            text = "Sign In",
            isLoading = uiState is AuthUiState.Loading,
            onClick = { viewModel.signInWithEmail(email, password) }
        )
    }
}

// ==========================================
// 2. SIGN UP SCREEN
// ==========================================

@Composable
fun SignUpScreen(
    viewModel: AuthViewModel = hiltViewModel(),
    onSignUpSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    // FIX: Safely handle state and reset it after success
    LaunchedEffect(uiState) {
        when (uiState) {
            is AuthUiState.Success -> {
                onSignUpSuccess()
                viewModel.resetState() // Clear the success state
            }
            else -> {}
        }
    }

    // Google Launcher
    val googleLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                val account = task.getResult(ApiException::class.java)
                account.idToken?.let { viewModel.signInWithGoogle(it) }
            } catch (e: ApiException) {
                Log.e("SignUpScreen", "Google Sign-In failed", e)
                viewModel.handleAuthError("Google Sign-In failed: ${e.statusCode}")
            }
        }
    }

    val signInIntent = rememberGoogleSignInIntent()

    AuthLayout(
        title = "Begin Journey",
        subtitle = "Create an account to explore ancient wisdom.",
        footerPrompt = "Already a seeker?",
        footerAction = "Log In",
        uiState = uiState,
        onGoogleClick = { googleLauncher.launch(signInIntent) },
        onFooterClick = onNavigateToLogin
    ) {
        // --- NAME FIELD ---
        CosmicTextField(
            value = name,
            onValueChange = { name = it },
            label = "Full Name",
            icon = Icons.Default.Person,
            keyboardType = KeyboardType.Text
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- EMAIL FIELD ---
        CosmicTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email Address",
            icon = Icons.Default.Email,
            keyboardType = KeyboardType.Email
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- PASSWORD FIELD ---
        CosmicTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            icon = Icons.Default.Lock,
            keyboardType = KeyboardType.Password,
            isPassword = true,
            isPasswordVisible = passwordVisible,
            onPasswordToggle = { passwordVisible = !passwordVisible },
            imeAction = ImeAction.Done
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- SIGN UP BUTTON ---
        CosmicButton(
            text = "Create Account",
            isLoading = uiState is AuthUiState.Loading,
            onClick = { viewModel.signUpWithEmail(name, email, password) }
        )
    }
}

// ==========================================
// 3. SHARED LAYOUT & UI COMPONENTS
// ==========================================

@Composable
fun AuthLayout(
    title: String,
    subtitle: String,
    footerPrompt: String,
    footerAction: String,
    uiState: AuthUiState,
    onGoogleClick: () -> Unit,
    onFooterClick: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    // Deep Cosmic Gradient Background
    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF0F2027), // Deep Space Black/Blue
            Color(0xFF203A43),
            Color(0xFF2C5364)  // Slate Blue
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush),
        contentAlignment = Alignment.Center
    ) {
        // Glassmorphism Card
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .wrapContentHeight()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Black.copy(alpha = 0.4f) // Translucent dark
            ),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Icon
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = Color(0xFFFFD700), // Gold
                    modifier = Modifier.size(40.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Titles
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color.White
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(32.dp))

                // --- FORM FIELDS INJECTED HERE ---
                content()

                Spacer(modifier = Modifier.height(24.dp))

                // "OR" Divider
                Row(verticalAlignment = Alignment.CenterVertically) {
                    HorizontalDivider(Modifier.weight(1f), color = Color.White.copy(0.2f))
                    Text(
                        " OR ",
                        color = Color.White.copy(0.5f),
                        style = MaterialTheme.typography.labelSmall
                    )
                    HorizontalDivider(Modifier.weight(1f), color = Color.White.copy(0.2f))
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Google Button
                GoogleSignInButton(onClick = onGoogleClick)

                // Error Message Display
                if (uiState is AuthUiState.Error) {
                    Spacer(modifier = Modifier.height(16.dp))
                    ErrorMessage(uiState.message)
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Footer (Switch between Login/Signup)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { onFooterClick() }
                ) {
                    Text(
                        text = footerPrompt,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = footerAction,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFFD700)
                        )
                    )
                }
            }
        }
    }
}

// --- CUSTOM COSMIC TEXT FIELD ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CosmicTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    keyboardType: KeyboardType,
    isPassword: Boolean = false,
    isPasswordVisible: Boolean = false,
    onPasswordToggle: () -> Unit = {},
    imeAction: ImeAction = ImeAction.Next
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = Color.White.copy(0.6f)) },
        leadingIcon = { Icon(icon, null, tint = Color(0xFFFFD700)) },
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = onPasswordToggle) {
                    Icon(
                        imageVector = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = null,
                        tint = Color.White.copy(0.6f)
                    )
                }
            }
        } else null,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        // Styled for Dark Theme
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFFFFD700),
            unfocusedBorderColor = Color.White.copy(0.2f),
            focusedContainerColor = Color.White.copy(0.05f),
            unfocusedContainerColor = Color.White.copy(0.05f),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = Color(0xFFFFD700)
        ),
        visualTransformation = if (isPassword && !isPasswordVisible) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = imeAction
        ),
        singleLine = true
    )
}

// --- CUSTOM COSMIC BUTTON ---
@Composable
fun CosmicButton(
    text: String,
    isLoading: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFFFD700), // Gold Background
            contentColor = Color.Black // Black Text
        ),
        enabled = !isLoading
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                color = Color.Black,
                strokeWidth = 2.dp
            )
        } else {
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        }
    }
}

@Composable
fun GoogleSignInButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White,
            contentColor = Color.Black
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "G",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                color = Color(0xFF4285F4)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Continue with Google",
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold)
            )
        }
    }
}

@Composable
fun ErrorMessage(message: String) {
    AnimatedVisibility(
        visible = true,
        enter = slideInVertically() + fadeIn()
    ) {
        Surface(
            color = Color(0xFFB00020).copy(alpha = 0.8f),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.ErrorOutline,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun rememberGoogleSignInIntent(): Intent {
    val context = LocalContext.current
    val webClientId = stringResource(id = R.string.default_web_client_id)
    return remember {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(webClientId)
            .requestEmail()
            .build()
        GoogleSignIn.getClient(context, gso).signInIntent
    }
}