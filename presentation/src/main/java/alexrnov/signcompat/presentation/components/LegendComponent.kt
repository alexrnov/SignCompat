package alexrnov.signcompat.presentation.components

import alexrnov.signcompat.domain.usecase.CompatLevel
import alexrnov.signcompat.presentation.R
import alexrnov.signcompat.presentation.toColor
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.FirstBaseline
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LegendComponent(
	modifier: Modifier = Modifier,
	maxFontScale: Float = 1.15f, // Ограничиваем рост шрифта до 115%
	isTablet: Boolean = false
) {
	val currentDensity = LocalDensity.current
	val limitedDensity = remember(currentDensity, maxFontScale) {
		Density(
			density = currentDensity.density,
			fontScale = currentDensity.fontScale.coerceAtMost(maxFontScale)
		)
	}

	CompositionLocalProvider(LocalDensity provides limitedDensity) {
		// 1. Заголовок
		Box(
			modifier = Modifier.fillMaxWidth(),
			contentAlignment = Alignment.Center,
		) {
			Text(
				modifier = Modifier.padding(top = 4.dp),
				text = stringResource(R.string.compat),
				style = MaterialTheme.typography.titleSmall.copy(
					platformStyle = PlatformTextStyle(includeFontPadding = false),
					lineHeightStyle = LineHeightStyle(
						alignment = LineHeightStyle.Alignment.Center,
						trim = LineHeightStyle.Trim.Both
					)
				),
				textAlign = TextAlign.Center,
				overflow = TextOverflow.Ellipsis,
				maxLines = 1,
				color = MaterialTheme.colorScheme.onSurfaceVariant,
			)
		}
		Column(
			modifier = modifier.fillMaxWidth().padding(bottom = if (isTablet) 12.dp else 6.dp),
			verticalArrangement = Arrangement.SpaceBetween // Одна общая пружина на всё!
		) {
			// 2. Первый ряд легенды
			Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {
				LegendItem(
					color = CompatLevel.IDEAL.toColor(),
					text = stringResource(R.string.level_ideal),
					modifier = Modifier.weight(0.5f)
				)
				LegendItem(
					color = CompatLevel.ACCEPTABLE.toColor(),
					text = stringResource(R.string.level_acceptable),
					modifier = Modifier.weight(0.5f)
				)
			}

			// 3. Второй ряд легенды
			Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {
				LegendItem(
					color = CompatLevel.HIGH.toColor(),
					text = stringResource(R.string.level_high),
					modifier = Modifier.weight(0.5f)
				)
				LegendItem(
					color = CompatLevel.LOW.toColor(),
					text = stringResource(R.string.level_low),
					modifier = Modifier.weight(0.5f)
				)
			}

			// 4. Третий ряд легенды
			Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {
				LegendItem(
					color = CompatLevel.NORMAL.toColor(),
					text = stringResource(R.string.level_normal),
					modifier = Modifier.weight(0.5f)
				)
				LegendItem(
					color = CompatLevel.VERY_LOW.toColor(),
					text = stringResource(R.string.level_very_low),
					modifier = Modifier.weight(0.5f)
				)
			}
		}
	}
}

@Composable
fun LegendItem(
	color: Color,
	text: String,
	modifier: Modifier = Modifier
) {
	val textStyle = MaterialTheme.typography.labelLarge.copy(
		platformStyle = PlatformTextStyle(includeFontPadding = false),
		lineHeightStyle = LineHeightStyle(
			alignment = LineHeightStyle.Alignment.Center,
			trim = LineHeightStyle.Trim.Both // Убираем невидимые отступы сверху/снизу
		)
	)
	val density = LocalDensity.current
	// Вычисляем размеры линии относительно высоты шрифта (например, длина = 2.5 высоты букв, толщина = 0.25)
	val lineWidth = with(density) { (textStyle.fontSize * 2.5f).toDp() }
	val lineHeight = with(density) { (textStyle.fontSize * 0.25f).toDp() }
	Row(
		modifier = modifier.fillMaxWidth(),
		verticalAlignment = Alignment.CenterVertically
	) {
		Box(
			modifier = Modifier
				.width(lineWidth)
				.height(lineHeight)
				.background(color, shape = CircleShape)
				.alignBy { placeable ->
					val xHeightCenterPx = with(density) { (textStyle.fontSize * 0.28f).roundToPx() }
					(placeable.measuredHeight / 2) + xHeightCenterPx
				}
		)

		Spacer(modifier = Modifier.width(8.dp))

		Text(
			text = text,
			modifier = Modifier
				.weight(1f) // Ограничиваем ширину текста оставшимся местом в Row
				.alignBy(FirstBaseline),
			style = textStyle,
			color = MaterialTheme.colorScheme.onSurfaceVariant,
			maxLines = 1,
			overflow = TextOverflow.Ellipsis
		)
	}
}