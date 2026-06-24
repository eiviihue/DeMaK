package com.demak.app.ui.screens.tutorial

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.demak.app.R
import com.demak.app.ui.components.DeMaKCard
import com.demak.app.ui.components.DeMaKPrimaryButton
import com.demak.app.ui.components.DeMaKSecondaryButton
import com.demak.app.ui.components.DeMaKTopBar
import com.demak.app.ui.navigation.DeMaKRoute
import com.demak.app.ui.theme.DeMaKBlue
import com.demak.app.ui.theme.DeMaKBluePale
import com.demak.app.ui.theme.DeMaKGreen
import com.demak.app.ui.theme.DeMaKGreenLight
import com.demak.app.ui.theme.DeMaKPink
import com.demak.app.ui.theme.DeMaKPurple
import com.demak.app.ui.theme.DeMaKTeal
import com.demak.app.ui.theme.DeMaKWhite

private const val DETAIL_TOTAL = 7

private data class DetailContent(
    @StringRes val title: Int,
    @StringRes val subtitle: Int,
    val icon: ImageVector,
    val color: Color,
)

private fun howArrayRes(step: Int): Int = when (step) {
    1 -> R.array.tutorial_how_1
    2 -> R.array.tutorial_how_2
    3 -> R.array.tutorial_how_3
    4 -> R.array.tutorial_how_4
    5 -> R.array.tutorial_how_5
    6 -> R.array.tutorial_how_6
    else -> R.array.tutorial_how_7
}

private fun tipsArrayRes(step: Int): Int = when (step) {
    1 -> R.array.tutorial_tips_1
    2 -> R.array.tutorial_tips_2
    3 -> R.array.tutorial_tips_3
    4 -> R.array.tutorial_tips_4
    5 -> R.array.tutorial_tips_5
    6 -> R.array.tutorial_tips_6
    else -> R.array.tutorial_tips_7
}

private fun detailContent(step: Int): DetailContent = when (step) {
    1 -> DetailContent(R.string.gesture_scroll_up, R.string.gesture_scroll_up_desc, Icons.Filled.RemoveRedEye, DeMaKPink)
    2 -> DetailContent(R.string.gesture_scroll_down, R.string.gesture_scroll_down_desc, Icons.Filled.RemoveRedEye, DeMaKGreenLight)
    3 -> DetailContent(R.string.gesture_next, R.string.gesture_next_desc, Icons.AutoMirrored.Filled.ArrowForward, DeMaKBluePale)
    4 -> DetailContent(R.string.gesture_prev, R.string.gesture_prev_desc, Icons.AutoMirrored.Filled.ArrowBack, DeMaKPink)
    5 -> DetailContent(R.string.gesture_confirm, R.string.gesture_confirm_desc, Icons.Filled.TouchApp, DeMaKPurple)
    6 -> DetailContent(R.string.gesture_zoom_in, R.string.gesture_zoom_in_desc, Icons.Filled.ZoomIn, DeMaKPink)
    else -> DetailContent(R.string.gesture_zoom_out, R.string.gesture_zoom_out_desc, Icons.Filled.ZoomOut, DeMaKBluePale)
}

@Composable
private fun TutorialScaffold(
    content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize().background(DeMaKBlue).padding(24.dp).verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content,
    )
}

@Composable
private fun IconCircle(icon: ImageVector, bg: Color) {
    Box(
        modifier = Modifier.size(120.dp).clip(CircleShape).background(bg),
        contentAlignment = Alignment.Center,
    ) { Icon(icon, contentDescription = null, tint = DeMaKWhite, modifier = Modifier.size(64.dp)) }
}

@Composable
private fun NavButtons(
    onPrev: () -> Unit,
    onNext: () -> Unit,
    nextEnabled: Boolean = true,
) {
    Row(Modifier.fillMaxWidth().padding(top = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        DeMaKSecondaryButton(stringResource(R.string.previous), onPrev, Modifier.weight(1f))
        DeMaKPrimaryButton(stringResource(R.string.next), onNext, Modifier.weight(1f), enabled = nextEnabled)
    }
}

@Composable
fun TutorialIntroScreen(navController: NavController) {
    TutorialScaffold {
        Text(stringResource(R.string.tutorial_langkah1_title), style = MaterialTheme.typography.headlineLarge, color = DeMaKWhite)
        Text(stringResource(R.string.tutorial_langkah1_subtitle), style = MaterialTheme.typography.bodyLarge, color = DeMaKWhite.copy(alpha = 0.9f), textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(32.dp))
        IconCircle(Icons.Filled.RemoveRedEye, DeMaKBluePale)
        Spacer(Modifier.height(32.dp))
        NavButtons(
            onPrev = { navController.popBackStack() },
            onNext = { navController.navigate(DeMaKRoute.TutorialPractice.route) },
        )
    }
}

@Composable
fun TutorialPracticeScreen(navController: NavController) {
    TutorialScaffold {
        Text(stringResource(R.string.tutorial_langkah2_title), style = MaterialTheme.typography.headlineLarge, color = DeMaKWhite)
        Text(stringResource(R.string.tutorial_langkah2_subtitle), style = MaterialTheme.typography.bodyLarge, color = DeMaKWhite.copy(alpha = 0.9f), textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(24.dp))
        DeMaKCard {
            Text(stringResource(R.string.tutorial_practice_sample), style = MaterialTheme.typography.bodyLarge)
        }
        NavButtons(
            onPrev = { navController.popBackStack() },
            onNext = { navController.navigate(DeMaKRoute.TutorialOverview.route) },
        )
    }
}

@Composable
fun TutorialOverviewScreen(navController: NavController) {
    TutorialScaffold {
        Text(stringResource(R.string.tutorial_overview_title), style = MaterialTheme.typography.headlineLarge, color = DeMaKWhite)
        Text(stringResource(R.string.tutorial_overview_subtitle), style = MaterialTheme.typography.bodyMedium, color = DeMaKWhite.copy(alpha = 0.9f), textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp, bottom = 16.dp))
        DeMaKCard(contentPadding = 8) {
            for (step in 1..DETAIL_TOTAL) {
                val c = detailContent(step)
                com.demak.app.ui.components.GestureListItem(
                    title = stringResource(c.title),
                    subtitle = stringResource(c.subtitle),
                    iconBackground = c.color,
                    icon = c.icon,
                    onClick = { navController.navigate(DeMaKRoute.TutorialDetail.create(step)) },
                )
            }
            com.demak.app.ui.components.GestureListItem(
                title = stringResource(R.string.gesture_input_text),
                subtitle = stringResource(R.string.gesture_input_text_desc),
                iconBackground = DeMaKTeal,
                icon = Icons.Filled.Keyboard,
                onClick = { navController.navigate(DeMaKRoute.TutorialKeyboard.route) },
            )
            com.demak.app.ui.components.GestureListItem(
                title = stringResource(R.string.gesture_voice),
                subtitle = stringResource(R.string.gesture_voice_desc),
                iconBackground = DeMaKPurple,
                icon = Icons.Filled.Mic,
                onClick = { navController.navigate(DeMaKRoute.TutorialVoice.route) },
            )
        }
    }
}

@Composable
fun TutorialDetailScreen(navController: NavController, step: Int) {
    val safeStep = step.coerceIn(1, DETAIL_TOTAL)
    val c = detailContent(safeStep)
    Column(modifier = Modifier.fillMaxSize().background(DeMaKBlue)) {
        DeMaKTopBar(
            stepText = stringResource(R.string.tutorial_step_format, safeStep, DETAIL_TOTAL),
            onBack = { navController.popBackStack() },
            onSkip = { navController.navigate(DeMaKRoute.TutorialKeyboard.route) },
            skipText = stringResource(R.string.skip),
        )
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp).verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(stringResource(c.title), style = MaterialTheme.typography.headlineMedium, color = DeMaKWhite)
            Text(stringResource(c.subtitle), style = MaterialTheme.typography.bodyLarge, color = DeMaKWhite.copy(alpha = 0.9f), modifier = Modifier.padding(top = 4.dp, bottom = 24.dp))
            IconCircle(c.icon, c.color)
            Spacer(Modifier.height(24.dp))
            val howTo = androidx.compose.ui.res.stringArrayResource(howArrayRes(safeStep))
            val tips = androidx.compose.ui.res.stringArrayResource(tipsArrayRes(safeStep))

            DeMaKCard(modifier = Modifier.padding(bottom = 12.dp).fillMaxWidth()) {
                Text(stringResource(R.string.tutorial_how_to), style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
                howTo.forEachIndexed { i, line ->
                    Row(Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(24.dp).clip(CircleShape).background(DeMaKBlue),
                            contentAlignment = Alignment.Center,
                        ) { Text("${i + 1}", color = DeMaKWhite, style = MaterialTheme.typography.bodyMedium) }
                        Text(line, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(start = 12.dp))
                    }
                }
            }
            DeMaKCard(modifier = Modifier.padding(bottom = 12.dp).fillMaxWidth()) {
                Text("💡 " + stringResource(R.string.tutorial_tips), style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
                tips.forEach { tip ->
                    Text("•  $tip", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 2.dp))
                }
            }
            NavButtons(
                onPrev = { navController.popBackStack() },
                onNext = {
                    if (safeStep < DETAIL_TOTAL) {
                        navController.navigate(DeMaKRoute.TutorialDetail.create(safeStep + 1))
                    } else {
                        navController.navigate(DeMaKRoute.TutorialKeyboard.route)
                    }
                },
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun TutorialKeyboardScreen(navController: NavController) {
    val predictor = remember { com.demak.app.service.input.PredictiveTextEngine() }
    var typed by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf("") }
    val word = remember { StringBuilder() }

    TutorialScaffold {
        Text(stringResource(R.string.tutorial_step_format, 1, 2), style = MaterialTheme.typography.titleLarge, color = DeMaKWhite)
        Text(stringResource(R.string.tutorial_keyboard_title), style = MaterialTheme.typography.headlineLarge, color = DeMaKWhite, modifier = Modifier.padding(top = 8.dp))
        Text(stringResource(R.string.tutorial_keyboard_subtitle), style = MaterialTheme.typography.bodyLarge, color = DeMaKWhite.copy(alpha = 0.9f), textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(16.dp))

        DeMaKCard(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = typed.ifEmpty { "…" },
                style = MaterialTheme.typography.bodyLarge,
            )
        }
        Spacer(Modifier.height(12.dp))

        // Live demo of the dwell-typing keyboard (tap keys to try it).
        androidx.compose.ui.viewinterop.AndroidView(
            modifier = Modifier.fillMaxWidth(),
            factory = { ctx ->
                lateinit var kb: com.demak.app.service.input.DeMaKKeyboardView
                kb = com.demak.app.service.input.DeMaKKeyboardView(
                    ctx,
                    object : com.demak.app.service.input.DeMaKKeyboardView.Listener {
                        override fun onChar(c: Char) {
                            word.append(c); typed += c
                            kb.setSuggestions(predictor.suggest(word.toString()))
                        }
                        override fun onDelete() {
                            if (typed.isNotEmpty()) typed = typed.dropLast(1)
                            if (word.isNotEmpty()) word.deleteCharAt(word.length - 1)
                            kb.setSuggestions(predictor.suggest(word.toString()))
                        }
                        override fun onSpace() { typed += " "; word.clear(); kb.setSuggestions(emptyList()) }
                        override fun onEnter() { typed += "\n"; word.clear(); kb.setSuggestions(emptyList()) }
                        override fun onMic() { /* demo: mic handled by the system IME */ }
                        override fun onSuggestion(s: String) {
                            typed = typed.dropLast(word.length) + "$s "
                            word.clear(); kb.setSuggestions(emptyList())
                        }
                    },
                )
                kb
            },
        )
        Spacer(Modifier.height(16.dp))
        NavButtons(
            onPrev = { navController.popBackStack() },
            onNext = { navController.navigate(DeMaKRoute.TutorialVoice.route) },
        )
    }
}

@Composable
fun TutorialVoiceScreen(navController: NavController) {
    TutorialScaffold {
        Text(stringResource(R.string.tutorial_step_format, 2, 2), style = MaterialTheme.typography.titleLarge, color = DeMaKWhite)
        Text(stringResource(R.string.tutorial_voice_title), style = MaterialTheme.typography.headlineLarge, color = DeMaKWhite, modifier = Modifier.padding(top = 8.dp))
        Text(stringResource(R.string.tutorial_voice_subtitle), style = MaterialTheme.typography.bodyLarge, color = DeMaKWhite.copy(alpha = 0.9f), textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(32.dp))
        IconCircle(Icons.Filled.Mic, DeMaKPurple)
        Spacer(Modifier.height(32.dp))
        NavButtons(
            onPrev = { navController.popBackStack() },
            onNext = { navController.navigate(DeMaKRoute.TutorialDone.route) },
        )
    }
}

@Composable
fun TutorialDoneScreen(
    navController: NavController,
    viewModel: TutorialViewModel = hiltViewModel(),
) {
    androidx.compose.runtime.LaunchedEffect(Unit) { viewModel.completeTutorial() }
    Column(
        modifier = Modifier.fillMaxSize().background(DeMaKBlue).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            modifier = Modifier.size(180.dp).clip(CircleShape).background(DeMaKGreen),
            contentAlignment = Alignment.Center,
        ) { Icon(Icons.Filled.Check, contentDescription = null, tint = DeMaKWhite, modifier = Modifier.size(96.dp)) }
        Text(stringResource(R.string.tutorial_done_title), style = MaterialTheme.typography.displayLarge, color = DeMaKWhite, modifier = Modifier.padding(top = 32.dp))
        Spacer(Modifier.height(32.dp))
        DeMaKPrimaryButton(
            text = stringResource(R.string.done),
            onClick = {
                navController.navigate(DeMaKRoute.Dashboard.route) {
                    popUpTo(DeMaKRoute.Landing.route) { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
