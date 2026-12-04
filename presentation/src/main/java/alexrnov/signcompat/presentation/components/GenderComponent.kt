package alexrnov.signcompat.presentation.components

import alexrnov.signcompat.domain.usecase.Gender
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Male
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
			modifier = modifier.fillMaxWidth().wrapContentHeight()
		) {
			GenderSelector(
				title = "Мой пол",
				selectedGender = userGender,
				onGenderSelected = onUserGenderSelected,
				modifier = Modifier.weight(0.5f)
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

		Row(
			modifier = Modifier.fillMaxWidth()
				.heightIn(max = 72.dp)
		) {
			genders.forEach { genderButton ->
				val isSelected = selectedGender == genderButton.type

				Surface(
					modifier = Modifier
						.weight(0.5f)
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
						modifier = Modifier
							.fillMaxSize()
							.border(width = 0.5.dp, color = dividerColor, shape = RectangleShape)
							.padding(start = 5.dp, end = 3.dp),
						verticalAlignment = Alignment.CenterVertically,
						horizontalArrangement = Arrangement.Start
					) {
						// 1. Сначала задаем размер круга с учетом высоты, и только потом отступ справа
						Box(
							modifier = Modifier
								.fillMaxHeight(0.75f) // Чуть уменьшили до 0.75f, чтобы на узких экранах оставалось место для текста
								.aspectRatio(1f, matchHeightConstraintsFirst = true) // Приоритет высоты, чтобы круг не сплющило
								.background(color = genderButton.ringColor, shape = CircleShape)
								.padding(3.dp), // Уменьшили толщину кольца для малых экранов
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
									modifier = Modifier.size(18.dp), // Жестко в dp, не зависит от настроек шрифта
									tint = Color.Black // Или нужный вам цвет
								)
							}
						}

						Spacer(modifier = Modifier.width(5.dp)) // Вынесли отступ в Spacer для надежности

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
	GenderButton(Gender.MALE, "Male", Gender.MALE.toColor()),
	GenderButton(Gender.FEMALE, "Female", Gender.FEMALE.toColor())
)