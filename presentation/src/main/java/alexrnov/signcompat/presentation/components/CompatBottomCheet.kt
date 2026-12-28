package alexrnov.signcompat.presentation.components

import alexrnov.signcompat.presentation.R
import alexrnov.signcompat.presentation.SelectedPairDetails
import alexrnov.signcompat.presentation.primaryBrighter
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.style.Hyphens
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompatibilityBottomSheet(
	isTablet: Boolean,
	isLandscape: Boolean,
	pairDetails: SelectedPairDetails,
	onDismiss: () -> Unit,
	maxFontScale: Float = 1.15f // Для читаемого текста с прокруткой можно оставить до 130%
) {
	val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
	val scrollState = rememberScrollState()

	ModalBottomSheet(
		onDismissRequest = onDismiss,
		sheetState = sheetState,
		modifier = Modifier.statusBarsPadding(),
		contentWindowInsets = {
			WindowInsets.navigationBars
				.only(WindowInsetsSides.Bottom)
		},
		sheetMaxWidth = when {
			isTablet -> if (isLandscape) 700.dp else BottomSheetDefaults.SheetMaxWidth
			else -> if (isLandscape) 500.dp else BottomSheetDefaults.SheetMaxWidth
		},
		//containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
		containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
		dragHandle = { BottomSheetDefaults.DragHandle() }
	) {
		// Обязательно внутри ModalBottomSheet, так как шторка рендерится в отдельном окне
		val currentDensity = LocalDensity.current
		val limitedDensity = remember(currentDensity, maxFontScale) {
			Density(
				density = currentDensity.density,
				fontScale = currentDensity.fontScale.coerceAtMost(maxFontScale)
			)
		}

		CompositionLocalProvider(LocalDensity provides limitedDensity) {
			Column(
				modifier = Modifier
					.fillMaxWidth()
					.padding(horizontal = horizontalPadding(isTablet))
					.padding(bottom = verticalPadding(isLandscape, isTablet)),
				horizontalAlignment = Alignment.CenterHorizontally,
				verticalArrangement = Arrangement.spacedBy(16.dp)
			) {
				// Прокручиваемая область для текста
				Box(
					modifier = Modifier
						.weight(1f, fill = false)
						.verticalScroll(scrollState)
				) {
					Text(
						text = pairDetails.description,
						style = MaterialTheme.typography.bodyMedium.copy(
							hyphens = Hyphens.Auto,
							lineBreak = LineBreak(
								strategy = LineBreak.Strategy.HighQuality,
								strictness = LineBreak.Strictness.Strict,
								wordBreak = LineBreak.WordBreak.Default
							),
							platformStyle = PlatformTextStyle(includeFontPadding = false)
						),
						color = MaterialTheme.colorScheme.onSurfaceVariant,
						textAlign = TextAlign.Justify,
						modifier = Modifier.fillMaxWidth()
					)
				}

				// Зафиксированная кнопка внизу
				Button(
					onClick = onDismiss,
					modifier = Modifier
						.then(if (isLandscape) Modifier.widthIn(max = 400.dp) else Modifier)
						.fillMaxWidth(),
					colors = ButtonDefaults.buttonColors(
						containerColor = MaterialTheme.colorScheme.primaryBrighter,
						contentColor = MaterialTheme.colorScheme.onPrimary
					)
				) {
					Text(
						text = stringResource(R.string.ok),
						style = MaterialTheme.typography.titleSmall
					)
				}
			}
		}
	}
}

fun horizontalPadding(isTablet: Boolean): Dp {
	return if (isTablet) 36.dp else 16.dp
}

fun verticalPadding(isLandscape: Boolean, isTablet: Boolean): Dp {
	return when {
		isLandscape -> if (isTablet) 28.dp else 8.dp
		else -> if (isTablet) 28.dp else 8.dp
	}
}