package com.ab.expensync

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ab.expensync.ui.sampleNav.SampleNavHost
import com.ab.expensync.ui.theme.ExpenSyncTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExpenSyncTheme(
                darkTheme = false,
                dynamicColor = false
            ) {
                SampleNavHost()
            }
        }
    }
}