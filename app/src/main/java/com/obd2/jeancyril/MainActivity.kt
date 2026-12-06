// SPDX-FileCopyrightText: 2026 Jean-Cyril Poiraud <jclgms@gmail.com>
// SPDX-License-Identifier: AGPL-3.0-only
package com.obd2.jeancyril

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.obd2.jeancyril.ui.ObdApp
import com.obd2.jeancyril.ui.ObdTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: ObdViewModel = viewModel()
            val settings by viewModel.settings.collectAsState()
            val systemDark = isSystemInDarkTheme()
            val light = when (settings.themeMode) {
                "light" -> true
                "system" -> !systemDark
                else -> false
            }
            ObdTheme(light = light) {
                ObdApp(viewModel)
            }
        }
    }
}
