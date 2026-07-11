package com.brahmanda.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyTermsScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Privacy & Terms") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFFAFAFA)
                )
            )
        },
        containerColor = Color(0xFFFAFAFA)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(20.dp)
        ) {
            // --- PRIVACY POLICY SECTION ---
            SectionHeader("Privacy Policy")
            SectionText(
                "Your privacy is important to us. It is Brahmanda's policy to respect your privacy regarding any information we may collect from you across our application.\n\n" +
                        "1. Information We Collect\n" +
                        "We only ask for personal information when we truly need it to provide a service to you. We collect it by fair and lawful means, with your knowledge and consent.\n\n" +
                        "2. Log Data\n" +
                        "When you access our servers via the app, we may automatically log the standard data provided by your device. This data is considered 'non-identifying information', as it does not personally identify you on its own."
            )

            Divider(modifier = Modifier.padding(vertical = 24.dp))

            // --- TERMS OF SERVICE SECTION ---
            SectionHeader("Terms of Service")
            SectionText(
                "1. Terms\n" +
                        "By accessing our app, 'Brahmanda', you are agreeing to be bound by these terms of service, all applicable laws and regulations, and agree that you are responsible for compliance with any applicable local laws.\n\n" +
                        "2. Use License\n" +
                        "Permission is granted to temporarily download one copy of the materials (information or software) on Brahmanda's application for personal, non-commercial transitory viewing only."
            )

            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        color = Color(0xFF311B92),
        modifier = Modifier.padding(bottom = 12.dp)
    )
}

@Composable
fun SectionText(content: String) {
    Text(
        text = content,
        style = MaterialTheme.typography.bodyMedium,
        color = Color.DarkGray,
        lineHeight = 22.sp
    )
}