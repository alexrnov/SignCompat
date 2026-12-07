package alexrnov.signcompat.presentation.components

import alexrnov.signcompat.domain.usecase.Gender
import alexrnov.signcompat.presentation.toColor
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Male
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GenderComponent(
	userGender: Gender,
	targetGender: Gender,
	onUserGenderSelected: (Gender) -> Unit,
	onTargetGenderSelected: (Gender) -> Unit,
	modifier: Modifier = Modifier,
	maxFontScale: Float = 1.15f // Ограничиваем рост шрифта для заголовков и кнопок пола
) {
	val currentDensity = LocalDensity.current
	val limitedDensity = remember(currentDensity, maxFontScale) {
		Density(
			density = currentDensity.density,
			fontScale = currentDensity.fontScale.coerceAtMost(maxFontScale)
		)
	}

	CompositionLocalProvider(LocalDensity provides limitedDensity) {
		Row(
			// IntrinsicSize.Min позволяет VerticalDivider занять ровно высоту соседей
			modifier = modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min),
			verticalAlignment = Alignment.CenterVertically
		) {
			GenderSelector(
				title = "Мой пол",
				selectedGender = userGender,
				onGenderSelected = onUserGenderSelected,
				modifier = Modifier.weight(0.5f)
			)

			VerticalDivider(
				modifier = Modifier
					.fillMaxHeight()
					.padding(vertical = 4.dp), // Опциональный отступ сверху и снизу
				thickness = 1.dp,
				color = Color.LightGray // Или MaterialTheme.colorScheme.outlineVariant
			)

			GenderSelector(
				title = "Пол других знаков",
				selectedGender = targetGender,
				onGenderSelected = onTargetGenderSelected,
				modifier = Modifier.weight(0.5f)
			)
		}
	}
}

@Composable
fun GenderSelector(
	title: String,
	selectedGender: Gender,
	onGenderSelected: (Gender) -> Unit,
	modifier: Modifier = Modifier
) {
	val dividerColor = Color.LightGray

	Column(
		modifier = modifier,
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Text(
			text = title,
			fontWeight = FontWeight.Bold,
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
			modifier = Modifier.fillMaxWidth(),
			color = MaterialTheme.colorScheme.onSurfaceVariant
		)

		// 1. Убрали fillMaxWidth(), добавили wrapContentWidth() и центрирование
		Row(
			modifier = Modifier
				.wrapContentWidth()
				.height(48.dp), // Лучше задать конкретную высоту вместо max = 72.dp, чтобы fillMaxHeight(0.75f) у круга работал предсказуемо
			horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally) // Добавили отступ между кнопками (при желании можно убрать)
		) {
			genders.forEach { genderButton ->
				val isSelected = selectedGender == genderButton.type

				Surface(
					// 2. Убрали weight(0.5f), поставили wrapContentWidth()
					modifier = Modifier
						.wrapContentWidth()
						.fillMaxHeight(),
					shape = RectangleShape,
					color = if (isSelected) {
						MaterialTheme.colorScheme.primaryContainer
					} else {
						MaterialTheme.colorScheme.surfaceContainer
					},
					onClick = { onGenderSelected(genderButton.type) }
				) {
					Row(
						// 3. Заменили fillMaxSize() на wrapContentWidth().fillMaxHeight()
						modifier = Modifier
							.wrapContentWidth()
							.fillMaxHeight()
							.border(width = 0.5.dp, color = dividerColor, shape = RectangleShape)
							.padding(horizontal = 10.dp), // Сделали симметричные отступы по бокам для аккуратного вида
						verticalAlignment = Alignment.CenterVertically,
						horizontalArrangement = Arrangement.Center
					) {
						Box(
							modifier = Modifier
								.fillMaxHeight(0.75f)
								.aspectRatio(1f, matchHeightConstraintsFirst = true)
								.background(color = genderButton.ringColor, shape = CircleShape)
								.padding(3.dp),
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
									modifier = Modifier.size(18.dp),
									tint = Color.Black
								)
							}
						}

						Spacer(modifier = Modifier.width(6.dp))

						Text(
							text = genderButton.name,
							maxLines = 1,
							softWrap = false,
							overflow = TextOverflow.Ellipsis,
							style = MaterialTheme.typography.labelSmall
						)
					}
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