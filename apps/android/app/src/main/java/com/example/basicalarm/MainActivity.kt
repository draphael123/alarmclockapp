package com.example.basicalarm

import android.Manifest
import android.app.AlarmManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.basicalarm.ui.AlarmViewModel
import com.example.basicalarm.ui.edit.EditAlarmScreen
import com.example.basicalarm.ui.home.HomeScreen
import com.example.basicalarm.ui.permissions.ExactAlarmPermissionBanner
import com.example.basicalarm.ui.permissions.NotificationPermissionDialog
import com.example.basicalarm.ui.theme.BasicAlarmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            BasicAlarmTheme {
                BasicAlarmApp()
            }
        }
    }
}

@Composable
fun BasicAlarmApp() {
    val navController = rememberNavController()
    val viewModel: AlarmViewModel = viewModel()
    val alarms by viewModel.alarms.collectAsState()
    val nextAlarmText by viewModel.nextAlarmText.collectAsState()
    val editingAlarm by viewModel.editingAlarm.collectAsState()

    // Permission handling
    var showNotificationDialog by remember { mutableStateOf(false) }
    var hasNotificationPermission by remember { mutableStateOf(true) }
    
    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasNotificationPermission = isGranted
    }

    // Check notification permission on Android 13+
    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            hasNotificationPermission = ContextCompat.checkSelfPermission(
                navController.context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            
            if (!hasNotificationPermission) {
                showNotificationDialog = true
            }
        }
    }

    // Notification permission dialog
    if (showNotificationDialog && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        NotificationPermissionDialog(
            onDismiss = { showNotificationDialog = false },
            onConfirm = {
                showNotificationDialog = false
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        )
    }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            Column(modifier = Modifier.fillMaxSize()) {
                ExactAlarmPermissionBanner()
                
                HomeScreen(
                    alarms = alarms,
                    nextAlarmText = nextAlarmText,
                    onAddAlarm = {
                        viewModel.setEditingAlarm(null)
                        navController.navigate("edit")
                    },
                    onEditAlarm = { alarm ->
                        viewModel.setEditingAlarm(alarm)
                        navController.navigate("edit")
                    },
                    onDeleteAlarm = { alarm ->
                        viewModel.deleteAlarm(alarm)
                    },
                    onToggleAlarm = { alarm ->
                        viewModel.toggleAlarmEnabled(alarm)
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        composable("edit") {
            EditAlarmScreen(
                alarm = editingAlarm,
                onSave = { alarm ->
                    if (editingAlarm != null) {
                        viewModel.updateAlarm(alarm)
                    } else {
                        viewModel.addAlarm(alarm)
                    }
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }
    }
}

