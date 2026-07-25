package com.example

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.MainViewModel
import com.example.ui.screens.*
import com.example.ui.theme.SeniorAssistantTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        requestRequiredPermissions()

        setContent {
            SeniorAssistantTheme {
                val navController = rememberNavController()
                val settings by viewModel.settings.collectAsStateWithLifecycle()
                val contacts by viewModel.contacts.collectAsStateWithLifecycle()
                val currentPlayingAudioId by viewModel.currentPlayingAudioId.collectAsStateWithLifecycle()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "launcher",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("launcher") {
                            MainLauncherScreen(
                                settings = settings,
                                onNavigateToDialer = { navController.navigate("dialer") },
                                onNavigateToGuides = { navController.navigate("guides") },
                                onNavigateToContacts = { navController.navigate("contacts") },
                                onNavigateToSettings = { navController.navigate("settings") },
                                onSpeak = { viewModel.speak(it) },
                                onTriggerSOS = { viewModel.triggerSOS() },
                                onLaunchApp = { pkg, fallback -> viewModel.launchAppByPackage(pkg, fallback) }
                            )
                        }

                        composable("dialer") {
                            QuickDialerScreen(
                                onBack = { navController.popBackStack() },
                                onSpeak = { viewModel.speak(it) }
                            )
                        }

                        composable("guides") {
                            VoiceGuidesScreen(
                                guides = viewModel.guides,
                                playingAudioId = currentPlayingAudioId,
                                onBack = { navController.popBackStack() },
                                onSpeak = { viewModel.speak(it) },
                                onPlayAudio = { id, script -> viewModel.playGuideAudio(id, script) },
                                onStopAudio = { viewModel.stopAudio() },
                                onStartOverlay = { title -> viewModel.launchOverlayGuide(title) }
                            )
                        }

                        composable("contacts") {
                            EmergencyContactsScreen(
                                contacts = contacts,
                                onBack = { navController.popBackStack() },
                                onAddContact = { name, phone, rel, isPrimary ->
                                    viewModel.addContact(name, phone, rel, isPrimary)
                                },
                                onDeleteContact = { viewModel.deleteContact(it) },
                                onSpeak = { viewModel.speak(it) }
                            )
                        }

                        composable("settings") {
                            CaregiverSettingsScreen(
                                settings = settings,
                                onBack = { navController.popBackStack() },
                                onUpdateSettings = { viewModel.updateSettings(it) },
                                onSpeak = { viewModel.speak(it) }
                            )
                        }
                    }
                }
            }
        }
    }

    private fun requestRequiredPermissions() {
        val permissions = mutableListOf(
            Manifest.permission.CALL_PHONE,
            Manifest.permission.SEND_SMS,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissions.add(Manifest.permission.POST_NOTIFICATIONS)
        }

        val missingPermissions = permissions.filter {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }

        if (missingPermissions.isNotEmpty()) {
            ActivityCompat.requestPermissions(this, missingPermissions.toTypedArray(), 101)
        }
    }
}
