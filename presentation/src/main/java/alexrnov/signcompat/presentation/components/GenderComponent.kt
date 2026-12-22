package alexrnov.signcompat.presentation.components

import alexrnov.signcompat.domain.usecase.Gender
import alexrnov.signcompat.presentation.R
import alexrnov.signcompat.presentation.border
import alexrnov.signcompat.presentation.primaryBrighter
import alexrnov.signcompat.presentation.toColor
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Male
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp

@Composable
fun GenderComponent(
	userGender: Gender,
	targetGender: Gender,
	onUserGenderSelected: (Gender) -> Unit,
	onTargetGenderSelected: (Gender) -> Unit,
	modifier: Modifier = Modifier,
	maxFontScale: Float = 1.15f,
	isLandscape: Boolean,
	isTablet: Boolean
) {
	val currentDensity = LocalDensity.current

	Box(
		modifier = modifier.fillMaxWidth(),
		contentAlignment = Alignment.Center,
		propagateMinConstraints = true
	) {
		val scaleFactor = if (isTablet) 1.35f else 1.0f

		val limitedDensity = remember(currentDensity, maxFontScale) {
			Density(
				density = currentDensity.density,
				fontScale = currentDensity.fontScale.coerceAtMost(maxFontScale)
			)
		}

		CompositionLocalProvider(LocalDensity provides limitedDensity) {
			Row(
				modifier = Modifier.fillMaxWidth(), // <-- УБРАЛИ height(IntrinsicSize.Min)
				verticalAlignment = Alignment.CenterVertically
			) {
				GenderSelector(
					title = stringResource(R.string.my_gender),
					selectedGender = userGender,
					onGenderSelected = onUserGenderSelected,
					scaleFactor = scaleFactor,
					modifier = Modifier.weight(0.5f),
					isLandscape = isLandscape,
					isTablet = isTablet
				)

				GenderSelector(
					title = stringResource(R.string.other_genders),
					selectedGender = targetGender,
					onGenderSelected = onTargetGenderSelected,
					scaleFactor = scaleFactor,
					modifier = Modifier.weight(0.5f),
					isLandscape = isLandscape,
					isTablet = isTablet
				)
			}
		}
	}
}

@Composable
fun GenderSelector(
	title: String,
	selectedGender: Gender,
	onGenderSelected: (Gender) -> Unit,
	scaleFactor: Float = 1.0f,
	modifier: Modifier = Modifier,
	isLandscape: Boolean,
	isTablet: Boolean
) {
	val dividerColor = MaterialTheme.colorScheme.border
	//val dividerColor = MaterialTheme.colorScheme.outline
	val strokeWidth = 1.dp // Единая толщина для всех линий
	val minButtonWidth = if (isTablet) 120.dp else 0.dp

	val buttonHeight = 48.dp * scaleFactor
	val horizontalPadding = 10.dp * scaleFactor
	val iconSize = 22.dp * scaleFactor
	val ringPadding = 3.dp * scaleFactor
	val spacerWidth = 6.dp * scaleFactor

	val titleStyle = MaterialTheme.typography.titleSmall
	val buttonTextStyle = if (scaleFactor > 1f) {
		MaterialTheme.typography.labelLarge.copy(
			fontSize = MaterialTheme.typography.labelLarge.fontSize * 1.15f
		)
	} else {
		MaterialTheme.typography.labelLarge
	}

	Column(
		modifier = modifier,
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.Center
	) {
		Text(
			text = title,
			style = titleStyle.copy(
				platformStyle = PlatformTextStyle(includeFontPadding = false),
				lineHeightStyle = LineHeightStyle(
					alignment = LineHeightStyle.Alignment.Center,
					trim = LineHeightStyle.Trim.Both
				)
			),
			textAlign = TextAlign.Center,
			overflow = TextOverflow.Ellipsis,
			maxLines = 1,
			modifier = Modifier
				.fillMaxWidth()
				.padding(top = if (!isLandscape && isTablet) 4.dp else 0.dp, bottom = if (isTablet) 4.dp else 1.dp),
			color = MaterialTheme.colorScheme.onSurfaceVariant
		)

		// Общая внешняя рамка вокруг обоих кнопок
		Row(
			modifier = Modifier
				.wrapContentWidth()
				.height(buttonHeight)
				.border(width = strokeWidth, color = dividerColor, shape = RectangleShape),
			horizontalArrangement = Arrangement.Center,
			verticalAlignment = Alignment.CenterVertically
		) {
			genders.forEachIndexed { index, genderButton ->
				val isSelected = selectedGender == genderButton.type

				Surface(
					modifier = Modifier
						.widthIn(min = minButtonWidth)
						.fillMaxHeight(),
					shape = RectangleShape,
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
					onClick = { onGenderSelected(genderButton.type) }
				) {
					Row(
						modifier = Modifier
							.wrapContentWidth()
							.fillMaxHeight()
							.padding(horizontal = horizontalPadding),
						verticalAlignment = Alignment.CenterVertically,
						horizontalArrangement = Arrangement.Center
					) {
						Box(
							modifier = Modifier
								.fillMaxHeight(0.75f)
								.aspectRatio(1f, matchHeightConstraintsFirst = true)
								.background(color = genderButton.ringColor, shape = CircleShape)
								.padding(ringPadding),
							contentAlignment = Alignment.Center
						) {
							Box(
								modifier = Modifier
									.fillMaxSize()
									.background(color = Color.White, shape = CircleShape),
								contentAlignment = Alignment.Center
							) {
								Icon(
									imageVector = if (genderButton.type == Gender.MALE) Icons.Default.Male else Icons.Default.Female,
									contentDescription = genderButton.name,
									modifier = Modifier.size(iconSize),
									tint = Color.Black.copy(alpha = 0.8f)
								)
							}
						}

						Spacer(modifier = Modifier.width(spacerWidth))

						Text(
							text = genderButton.name,
							color = LocalContentColor.current, // Гарантирует применение contentColor от Surface
							maxLines = 1,
							softWrap = false,
							style = buttonTextStyle,
							fontWeight = FontWeight.SemiBold,
						)
					}
				}

				// Одиночный разделитель строго МЕЖДУ кнопками (ровно 1.dp, без удвоения)
				if (index < genders.lastIndex) {
					VerticalDivider(
						modifier = Modifier.fillMaxHeight(),
						thickness = strokeWidth,
						color = dividerColor
					)
				}
			}
		}
	}
}

data class GenderButton(
	val type: Gender,
	val name: String,
	val ringColor: Color
)

val genders = listOf(
	GenderButton(Gender.MALE, "M", Gender.MALE.toColor()),
	GenderButton(Gender.FEMALE, "F", Gender.FEMALE.toColor())
)