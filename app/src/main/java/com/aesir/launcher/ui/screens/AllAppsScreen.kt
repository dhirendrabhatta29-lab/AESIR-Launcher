package com.aesir.launcher.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Message
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aesir.launcher.R
import com.aesir.launcher.data.models.AppItem
import com.aesir.launcher.data.service.InstalledAppMatcher
import com.aesir.launcher.data.service.SettingSearchResult
import com.aesir.launcher.data.service.UniversalSearchManager
import com.aesir.launcher.ui.util.DateTimeUtils
import com.aesir.launcher.ui.util.LauncherHaptics
import com.aesir.launcher.ui.util.TrackScrollHaptics
import com.aesir.launcher.ui.viewmodel.LauncherScreen
import com.aesir.launcher.ui.viewmodel.LauncherUiState
import java.text.SimpleDateFormat
import java.util.Locale
import kotlin.math.abs

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AllAppsScreen(
    state: LauncherUiState,
    onLaunchApp: (AppItem) -> Unit,
    onLongPressApp: (AppItem) -> Unit,
    onNavigate: (LauncherScreen) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    iconPackManager: com.aesir.launcher.data.service.IconPackManager? = null,
    onRequestFinderPermissions: () -> Unit = {},
    onRequestRootAccess: () -> Unit = {},
    onOpenSettings: () -> Unit = {},
    onExitSearchOnlyMode: () -> Unit = {},
    onOpenCategoryManager: () -> Unit = {},
    onOpenIconPackSheet: () -> Unit = {},
    onMoveAppInFolder: (categoryId: String, orderedIds: List<String>, appId: String, delta: Int) -> Unit = { _, _, _, _ -> },
    onPromoteAppInFolder: (categoryId: String, orderedIds: List<String>, appId: String) -> Unit = { _, _, _ -> },
    onResetFolderOrder: (categoryId: String) -> Unit = {}
) {
    when (state.appDrawerStyle) {
        com.aesir.launcher.data.models.AppDrawerStyle.IOS_LIBRARY -> IosAppLibraryDrawer(
            state = state,
            onLaunchApp = onLaunchApp,
            onLongPressApp = onLongPressApp,
            onNavigate = onNavigate,
            onSearchQueryChange = onSearchQueryChange,
            onOpenSettings = onOpenSettings,
            iconPackManager = iconPackManager,
            modifier = modifier,
            onOpenCategoryManager = onOpenCategoryManager,
            onOpenIconPackSheet = onOpenIconPackSheet,
            onMoveAppInFolder = onMoveAppInFolder,
            onPromoteAppInFolder = onPromoteAppInFolder,
            onResetFolderOrder = onResetFolderOrder
        )
        com.aesir.launcher.data.models.AppDrawerStyle.PIXEL_DRAWER -> PixelAppDrawer(
            state = state,
            onLaunchApp = onLaunchApp,
            onLongPressApp = onLongPressApp,
            onNavigate = onNavigate,
            onSearchQueryChange = onSearchQueryChange,
            onOpenSettings = onOpenSettings,
            iconPackManager = iconPackManager,
            modifier = modifier,
            onOpenIconPackSheet = onOpenIconPackSheet
        )
        com.aesir.launcher.data.models.AppDrawerStyle.CLASSIC -> NeoMinimalAppDrawer(
            state = state,
            onLaunchApp = onLaunchApp,
            onLongPressApp = onLongPressApp,
            onNavigate = onNavigate,
            onSearchQueryChange = onSearchQueryChange,
            modifier = modifier,
            isCompact = true,
            iconPackManager = iconPackManager,
            onRequestFinderPermissions = onRequestFinderPermissions,
            onRequestRootAccess = onRequestRootAccess,
            onOpenSettings = onOpenSettings,
            onExitSearchOnlyMode = onExitSearchOnlyMode,
            onOpenCategoryManager = onOpenCategoryManager,
            onOpenIconPackSheet = onOpenIconPackSheet
        )
        com.aesir.launcher.data.models.AppDrawerStyle.NEO_MINIMAL -> NeoMinimalAppDrawer(
            state = state,
            onLaunchApp = onLaunchApp,
            onLongPressApp = onLongPressApp,
            onNavigate = onNavigate,
            onSearchQueryChange = onSearchQueryChange,
            modifier = modifier,
            isCompact = false,
            iconPackManager = iconPackManager,
            onRequestFinderPermissions = onRequestFinderPermissions,
            onRequestRootAccess = onRequestRootAccess,
            onOpenSettings = onOpenSettings,
            onExitSearchOnlyMode = onExitSearchOnlyMode,
            onOpenCategoryManager = onOpenCategoryManager,
            onOpenIconPackSheet = onOpenIconPackSheet
        )
    }
}



@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AllAppsRowItem(
    app: AppItem,
    showMonogram: Boolean,
    iconDisplayMode: com.aesir.launcher.data.models.IconDisplayMode = com.aesir.launcher.data.models.IconDisplayMode.TEXT_ONLY,
    iconPackPackage: String = "",
    iconPackManager: com.aesir.launcher.data.service.IconPackManager? = null,
    minimalConfig: com.aesir.launcher.data.models.MinimalIconPackConfig = com.aesir.launcher.data.models.MinimalIconPackConfig(),
    alignment: com.aesir.launcher.data.models.AllAppsAlignment = com.aesir.launcher.data.models.AllAppsAlignment.LEFT,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    val rowArrangement = when (alignment) {
        com.aesir.launcher.data.models.AllAppsAlignment.LEFT -> Arrangement.Start
        com.aesir.launcher.data.models.AllAppsAlignment.CENTER -> Arrangement.Center
        com.aesir.launcher.data.models.AllAppsAlignment.RIGHT -> Arrangement.End
    }
    val textAlignment = when (alignment) {
        com.aesir.launcher.data.models.AllAppsAlignment.LEFT -> TextAlign.Start
        com.aesir.launcher.data.models.AllAppsAlignment.CENTER -> TextAlign.Center
        com.aesir.launcher.data.models.AllAppsAlignment.RIGHT -> TextAlign.End
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(6.dp))
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick
            )
            .padding(vertical = 12.dp, horizontal = 4.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = rowArrangement,
            modifier = Modifier.weight(1f)
        ) {
            val shouldShowIcon = iconDisplayMode != com.aesir.launcher.data.models.IconDisplayMode.TEXT_ONLY && alignment == com.aesir.launcher.data.models.AllAppsAlignment.LEFT
            if (shouldShowIcon) {
                com.aesir.launcher.ui.components.AppIcon(
                    app = app,
                    mode = iconDisplayMode,
                    iconPackPackage = iconPackPackage,
                    iconPackManager = iconPackManager,
                    minimalConfig = minimalConfig,
                    size = 32.dp
                )
                Spacer(modifier = Modifier.width(14.dp))
            }

            Text(
                text = app.label,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = 0.2.sp,
                    textAlign = textAlignment
                ),
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        if (app.isPinned) {
            Box(
                modifier = Modifier
                    .padding(end = 6.dp)
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
            )
        }
    }
}
