package alexrnov.signcompat.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import alexrnov.signcompat.presentation.R

@Composable
fun DisclaimerDialog(
	isLandscape: Boolean,
	isTablet: Boolean,
	onAccept: () -> Unit
) {
	// Рассчитываем ширину фрейма с учетом типа устройства и ориентации
	val maxDialogWidth = when {
		isTablet && isLandscape -> 700.dp
		isTablet -> 600.dp
		isLandscape -> 520.dp
		else -> 360.dp
	}

	val widthFraction = when {
		isTablet && isLandscape -> 0.78f
		isTablet -> 0.85f
		isLandscape -> 0.75f
		else -> 0.9f
	}

	val contentPadding = if (isTablet) 32.dp else 24.dp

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
				.fillMaxWidth(widthFraction),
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
					style = if (isTablet) {
						MaterialTheme.typography.headlineSmall
					} else {
						MaterialTheme.typography.titleLarge
					},
					textAlign = TextAlign.Center,
					color = MaterialTheme.colorScheme.onSurface
				)

				Spacer(modifier = Modifier.height(if (isTablet) 20.dp else 16.dp))

				Text(
					text = stringResource(R.string.disclaimer_description),
					style = if (isTablet) {
						MaterialTheme.typography.bodyLarge
					} else {
						MaterialTheme.typography.bodyMedium
					},
					textAlign = TextAlign.Center,
					color = MaterialTheme.colorScheme.onSurfaceVariant
				)

				Spacer(modifier = Modifier.height(if (isTablet) 32.dp else 24.dp))

				Button(
					onClick = onAccept,
					modifier = Modifier
						.widthIn(min = if (isTablet) 180.dp else 140.dp)
						.heightIn(min = if (isTablet) 48.dp else 40.dp)
				) {
					Text(
						text = stringResource(R.string.ok),
						style = if (isTablet) {
							MaterialTheme.typography.titleMedium
						} else {
							MaterialTheme.typography.labelLarge
						}
					)
				}
			}
		}
	}
}