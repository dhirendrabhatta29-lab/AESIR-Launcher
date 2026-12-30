package com.aesir.launcher

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.aesir.launcher.ui.screens.HomeScreen
import com.aesir.launcher.ui.theme.FreeLauncherTheme
import com.aesir.launcher.ui.theme.LauncherFont
import com.aesir.launcher.ui.theme.LauncherThemeMode
import com.aesir.launcher.ui.viewmodel.LauncherUiState
import java.util.Date
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w360dp-h780dp-xxhdpi", sdk = [34])
class GreetingScreenshotTest {

  @get:Rule val composeTestRule = createComposeRule()

  @Test
  fun home_screen_screenshot() {
    composeTestRule.setContent {
      FreeLauncherTheme(
        themeMode = LauncherThemeMode.OLED_BLACK,
        launcherFont = LauncherFont.MINIMAL_SANS
      ) {
        HomeScreen(
          state = LauncherUiState(),
          currentTimeFlow = kotlinx.coroutines.flow.MutableStateFlow(Date()),
          onNavigate = {},
          onOpenSettings = {}
        )
      }
    }

    composeTestRule.onRoot()
  }
}
