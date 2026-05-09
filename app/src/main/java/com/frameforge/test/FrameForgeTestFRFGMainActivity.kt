package com.frameforge.test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import com.frameforge.test.ui.composable.approot.AppRoot
import com.frameforge.test.ui.theme.EmeraldDeep
import com.frameforge.test.ui.theme.ServiceFRFGTheme

class FrameForgeTestFRFGMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(EmeraldDeep.toArgb()))
        setContent {
            ServiceFRFGTheme {
                AppRoot()
            }
        }
    }
}