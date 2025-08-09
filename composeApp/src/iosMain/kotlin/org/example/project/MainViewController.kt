package org.example.project

import androidx.compose.ui.window.ComposeUIViewController
import org.example.project.di.KoinHelper

fun MainViewController() = ComposeUIViewController {
    KoinHelper.initKoin()
    App()

}