package com.frameforge.test.ui.composable.screen.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel
import com.frameforge.test.R
import com.frameforge.test.ui.theme.EmeraldDeep
import com.frameforge.test.ui.theme.ForestDark
import com.frameforge.test.ui.theme.ForestSurface
import com.frameforge.test.ui.theme.MintBackground
import com.frameforge.test.ui.viewmodel.SPRBTSplashVM

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    viewModel: SPRBTSplashVM = koinViewModel(),
    onNavigateToHomeScreen: () -> Unit,
    onNavigateToOnboarding: () -> Unit,
) {
    val onboardedState by viewModel.onboardedState.collectAsStateWithLifecycle()
    val alpha = remember { Animatable(0f) }
    val scale = remember { Animatable(0.75f) }

    LaunchedEffect(Unit) {
        alpha.animateTo(1f, animationSpec = tween(900))
        scale.animateTo(1f, animationSpec = tween(900))
    }
    LaunchedEffect(onboardedState) {
        delay(1600)
        if (onboardedState) onNavigateToHomeScreen() else onNavigateToOnboarding()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ForestDark),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(128.dp)
                    .alpha(alpha.value)
                    .scale(scale.value)
                    .clip(RoundedCornerShape(28.dp))
                    .background(EmeraldDeep),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = R.drawable.icon,
                    contentDescription = stringResource(R.string.app_name),
                    modifier = Modifier.size(96.dp),
                )
            }
            Spacer(modifier = Modifier.height(28.dp))
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = MintBackground
                ),
                modifier = Modifier.alpha(alpha.value),
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Technology Consulting & Solutions",
                style = MaterialTheme.typography.bodyMedium.copy(color = EmeraldDeep),
                modifier = Modifier.alpha(alpha.value),
            )
        }
    }
}
