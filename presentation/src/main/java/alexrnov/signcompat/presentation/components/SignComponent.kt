package alexrnov.signcompat.presentation.components

import alexrnov.signcompat.domain.usecase.ZodiacSign
import alexrnov.signcompat.presentation.getZodiacSigns
import alexrnov.signcompat.presentation.primaryBrighter
import alexrnov.signcompat.presentation.signBackgroundColorBottom
import alexrnov.signcompat.presentation.signBackgroundColorTop
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.EmojiSupportMatch
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp

@Composable
fun SignComponent(
	selectedSign: ZodiacSign,
	onSignSelected: (ZodiacSign) -> Unit,
	modifier: Modifier = Modifier,
	maxFontScale: Float = 1.15f,
	isTablet: Boolean
) {
	val signs = remember { getZodiacSigns() }
	val rows = remember(signs) { signs.chunked(3) }

	val whiteEmojiStyle = TextStyle(
		color = Color.White,
		platformStyle = PlatformTextStyle(emojiSupportMatch = EmojiSupportMatch.None)
	)

	val currentDensity = LocalDensity.current
	val limitedDensity = remember(currentDensity, maxFontScale) {
		Density(
			density = currentDensity.density,
			fontScale = currentDensity.fontScale.coerceAtMost(maxFontScale)
		)
	}
	val dividerColor = Color.LightGray
	val strokeWidth = 1.dp // Единая толщина для внешней рамки и внутренних линий

	CompositionLocalProvider(LocalDensity provides limitedDensity) {
		Column(modifier = modifier.fillMaxWidth()) {
			SignTitle(isTablet)

			Column(
				modifier = Modifier
					.fillMaxWidth()
					.weight(1f)
					.border(width = strokeWidth, color = dividerColor, shape = RectangleShape)
			) {
				rows.forEachIndexed { rowIndex, rowItems ->
					Row(
						modifier = Modifier
							.fillMaxWidth()
							.weight(1f)
					) {
						rowItems.forEachIndexed { colIndex, sign ->
							val isSelected = selectedSign == sign.type

							Surface(
								modifier = Modifier
									.weight(1f)
									.fillMaxHeight(),
								shape = RectangleShape,
								/*
								color = if (isSelected) {
									MaterialTheme.colorScheme.primaryContainer // Чистый мятно-зеленый (0xFFBEF0B2)
								} else {
									MaterialTheme.colorScheme.surfaceContainerLow // Чистый светлый фон (0xFFF2F5EB)
								},
								contentColor = if (isSelected) {
									MaterialTheme.colorScheme.onPrimaryContainer // Темно-зеленый текст (0xFF265022)
								} else {
									MaterialTheme.colorScheme.onSurfaceVariant
								},
*/

/*
								color = if (isSelected) {
									MaterialTheme.colorScheme.secondary // Насыщенный, но спокойный акцент
								} else {
									MaterialTheme.colorScheme.surfaceContainerHigh // Нейтральный фон
								},
								contentColor = if (isSelected) {
									MaterialTheme.colorScheme.onSecondary
								} else {
									MaterialTheme.colorScheme.onSurfaceVariant
								},
*/

								color = if (isSelected) {
									MaterialTheme.colorScheme.primaryBrighter
								} else {
									MaterialTheme.colorScheme.surfaceVariant
								},
								contentColor = if (isSelected) {
									MaterialTheme.colorScheme.onPrimary
								} else {
									MaterialTheme.colorScheme.onSurfaceVariant
								},

								onClick = { onSignSelected(sign.type) }
							) {
								Row(
									modifier = Modifier
										.fillMaxSize()
										// <-- УБРАЛИ .border(width = 0.5.dp, ...) отсюда!
										.padding(start = 5.dp),
									verticalAlignment = Alignment.CenterVertically
								) {
									BoxWithConstraints(
										modifier = Modifier
											.fillMaxHeight(0.6f)
											.aspectRatio(1f, matchHeightConstraintsFirst = true)
											.background(
												brush = Brush.verticalGradient(
													colors = listOf(
														signBackgroundColorTop,
														signBackgroundColorBottom
													)
												),
												shape = CircleShape
											),
										contentAlignment = Alignment.Center
									) {
										val adaptiveIconSize = with(currentDensity) {
											(constraints.maxHeight * 0.65f).toSp()
										}

										Text(
											text = sign.icon,
											style = whiteEmojiStyle.copy(
												fontSize = adaptiveIconSize,
												lineHeight = adaptiveIconSize
											)
										)
									}

									Column(
										modifier = Modifier
											.weight(1f)
											.fillMaxHeight()
											.padding(horizontal = 3.dp, vertical = 2.dp),
										horizontalAlignment = Alignment.CenterHorizontally,
										verticalArrangement = Arrangement.SpaceEvenly
									) {
										Text(
											text = sign.name,
											modifier = Modifier
												.padding(end = 2.dp)
												.then(
													if (isSelected) {
														Modifier.basicMarquee(iterations = Int.MAX_VALUE)
													} else {
														Modifier
													}
												),
											maxLines = 1,
											overflow = if (isSelected) TextOverflow.Clip else TextOverflow.Ellipsis,
											style = MaterialTheme.typography.labelLarge.copy(
												platformStyle = PlatformTextStyle(includeFontPadding = false),
												lineHeightStyle = LineHeightStyle(
													alignment = LineHeightStyle.Alignment.Center,
													trim = LineHeightStyle.Trim.Both
												)
											)
										)
										Text(
											text = sign.period,
											maxLines = 1,
											overflow = TextOverflow.Ellipsis,
											style = MaterialTheme.typography.bodySmall.copy(
												platformStyle = PlatformTextStyle(includeFontPadding = false),
												lineHeightStyle = LineHeightStyle(
													alignment = LineHeightStyle.Alignment.Center,
													trim = LineHeightStyle.Trim.Both
												)
											)
										)
									}
								}
							}

							// Вертикальный разделитель только МЕЖДУ столбцами
							if (colIndex < rowItems.lastIndex) {
								VerticalDivider(
									modifier = Modifier.fillMaxHeight(),
									thickness = strokeWidth,
									color = dividerColor
								)
							}
						}
					}

					// Горизонтальный разделитель только МЕЖДУ рядами
					if (rowIndex < rows.lastIndex) {
						HorizontalDivider(
							modifier = Modifier.fillMaxWidth(),
							thickness = strokeWidth,
							color = dividerColor
						)
					}
				}
			}
		}
	}
}

@Composable
fun SignTitle(isTablet: Boolean) {
	Box(
		modifier = Modifier.fillMaxWidth().padding(
			top = if (isTablet) 10.dp else 0.dp,
			bottom = if (isTablet) 4.dp else 1.dp
		),
		contentAlignment = Alignment.Center
	) {
		Text(
			text = "Мой зодиакальный знак",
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
}

data class Sign(
	val type: ZodiacSign,
	val name: String,
	val icon: String,
	val period: String
)