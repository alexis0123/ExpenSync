package com.ab.expensync.ui.sampleNav.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

@Composable
fun SampleHome(
    goToDetails: (String) -> Unit,
    goToSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 100.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text("This is Home")
        Text(
            text = "Alexis",
            modifier = Modifier
                .clickable(onClick = { goToDetails("Alexis") }),
            style = TextStyle(textDecoration = TextDecoration.Underline)
        )
        Text(
            text = "Lorie",
            modifier = Modifier
                .clickable(onClick = { goToDetails("Lorie") }),
            style = TextStyle(textDecoration = TextDecoration.Underline)
        )
        Button(onClick = goToSettings) { Text("Settings") }
    }
}