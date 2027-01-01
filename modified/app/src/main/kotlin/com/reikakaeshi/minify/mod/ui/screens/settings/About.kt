package com.reikakaeshi.minify.mod.ui.screens.settings

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import com.reikakaeshi.minify.mod.BuildConfig
import com.reikakaeshi.minify.mod.LocalPlayerAwareWindowInsets
import com.reikakaeshi.minify.mod.ui.components.themed.Header
import com.reikakaeshi.minify.mod.ui.styling.LocalAppearance
import com.reikakaeshi.minify.mod.utils.secondary

@ExperimentalAnimationApi
@Composable
fun About() {
    val (colorPalette, typography) = LocalAppearance.current
    val uriHandler = LocalUriHandler.current
    Column(
        modifier = Modifier
            .background(colorPalette.background0)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                LocalPlayerAwareWindowInsets.current
                    .only(WindowInsetsSides.Vertical + WindowInsetsSides.End)
                    .asPaddingValues()
            )
    ) {
        Header(title = "About Minify") {
            BasicText(
                text = "v${BuildConfig.VERSION_NAME} by Reika · 1 January 2027",
                style = typography.s.secondary
            )
        }
        SettingsEntryGroupText(title = "DEVELOPER")
        SettingsEntry(title = "Reika", text = "Instagram: @vel.euphoria", onClick = {
            uriHandler.openUri("https://www.instagram.com/vel.euphoria")
        })
        SettingsEntry(title = "Facebook", text = "Rei Ka", onClick = {})
        SettingsEntry(title = "Email", text = "reikakaeshi@gmail.com", onClick = {
            uriHandler.openUri("mailto:reikakaeshi@gmail.com")
        })
        SettingsGroupSpacer()
        SettingsEntryGroupText(title = "PROJECT")
        SettingsEntry(title = "GitHub", text = "github.com/Reikakaeshi/Minify", onClick = {
            uriHandler.openUri("https://github.com/Reikakaeshi/Minify")
        })
        SettingsEntry(title = "Report an issue", text = "You will be redirected to GitHub", onClick = {
            uriHandler.openUri("https://github.com/Reikakaeshi/Minify/issues")
        })
        SettingsGroupSpacer()
        SettingsEntryGroupText(title = "LICENSE")
        SettingsDescription(
            text = "Minify is free software licensed under GPL-3.0. This modified version is based on ViMusic by vfsfitvnm; original copyright and license notices are preserved in the source repository. Minify is not affiliated with Spotify, YouTube or Google."
        )
    }
}
