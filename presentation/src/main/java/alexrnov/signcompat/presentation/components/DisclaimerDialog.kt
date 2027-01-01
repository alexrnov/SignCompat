package alexrnov.signcompat.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.style.Hyphens
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import alexrnov.signcompat.presentation.R
import alexrnov.signcompat.presentation.primaryBrighter


@Composable
fun DisclaimerDialog(
	isLandscape: Boolean,
	isTablet: Boolean,
	onAccept: () -> Unit
) {
	val maxDialogWidth = when {
		isTablet && isLandscape -> 680.dp
		isTablet -> 600.dp
		isLandscape -> 480.dp
		else -> 360.dp
	}

	val widthFraction = when {
		isTablet && isLandscape -> 0.78f
		isTablet -> 0.85f
		isLandscape -> 0.75f
		else -> 0.9f
	}

	val contentPadding = if (isTablet) 24.dp else 16.dp
	// 1. Создаем состояние скролла
	val scrollState = rememberScrollState()

	Dialog(
		onDismissRequest = { /* Блокируем закрытие по тапу мимо */ },
		properties = DialogProperties(
			dismissOnBackPress = false,
			dismissOnClickOutside = false,
			usePlatformDefaultWidth = false
		)
	) {
		Surface(
			modifier = Modifier
				.widthIn(max = maxDialogWidth)
				.fillMaxWidth(widthFraction)
				// Небольшой отступ сверху и снизу на случай очень низких экранов (например, в альбомной ориентации)
				.padding(vertical = 16.dp),
			shape = RoundedCornerShape(if (isTablet) 32.dp else 28.dp),
			color = MaterialTheme.colorScheme.surfaceContainerHigh,
			tonalElevation = 6.dp
		) {
			Column(
				modifier = Modifier.padding(contentPadding),
				horizontalAlignment = Alignment.CenterHorizontally
			) {
				Text(
					text = stringResource(R.string.disclaimer_title),
					style = MaterialTheme.typography.titleLarge,
					textAlign = TextAlign.Center,
					color = MaterialTheme.colorScheme.onSurface
				)

				Spacer(modifier = Modifier.height(if (isTablet) 20.dp else 16.dp))

				// 2. Оборачиваем текст в Box с weight(1f, fill = false) и verticalScroll
				Box(
					modifier = Modifier
						.weight(1f, fill = false)
						.verticalScroll(scrollState)
				) {
					Text(
						text = stringResource(R.string.disclaimer_description),
						style = MaterialTheme.typography.bodyMedium.copy(
							hyphens = Hyphens.Auto,
							lineBreak = LineBreak(
								strategy = LineBreak.Strategy.HighQuality,
								strictness = LineBreak.Strictness.Strict,
								wordBreak = LineBreak.WordBreak.Default
							),
							platformStyle = PlatformTextStyle(includeFontPadding = false)
						),
						textAlign = TextAlign.Center,
						color = MaterialTheme.colorScheme.onSurfaceVariant
					)
				}

				Spacer(modifier = Modifier.height(if (isTablet) 32.dp else 24.dp))

				Button(
					onClick = onAccept,
					modifier = Modifier
						.widthIn(min = if (isTablet) 180.dp else 140.dp)
						.heightIn(min = if (isTablet) 48.dp else 40.dp)
						.padding(bottom = if (isTablet) 8.dp else 0.dp),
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