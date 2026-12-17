package alexrnov.signcompat.presentation

import alexrnov.signcompat.domain.usecase.CompatLevel
import alexrnov.signcompat.domain.usecase.ZodiacSign
import alexrnov.signcompat.domain.usecase.Gender
import alexrnov.signcompat.presentation.components.Sign
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

fun getZodiacSigns() = listOf(
	Sign(ZodiacSign.ARIES, "Овен", "♈\uFE0E", "21.03-19.04"),
	Sign(ZodiacSign.TAURUS, "Телец", "♉\uFE0E", "20.04-20.05"),
	Sign(ZodiacSign.GEMINI, "Близнецы", "♊\uFE0E", "21.05-20.06"),
	Sign(ZodiacSign.CANCER, "Рак", "♋\uFE0E", "21.06-22.07"),
	Sign(ZodiacSign.LEO, "Лев", "♌\uFE0E", "23.07-22.08"),
	Sign(ZodiacSign.VIRGO, "Дева", "♍\uFE0E", "23.08-22.09"),
	Sign(ZodiacSign.LIBRA, "Весы", "♎\uFE0E", "23.09-22.10"),
	Sign(ZodiacSign.SCORPIO, "Скорпион", "♏\uFE0E", "23.10-21.11"),
	Sign(ZodiacSign.SAGITTARIUS, "Стрелец", "♐\uFE0E", "22.11-21.12"),
	Sign(ZodiacSign.CAPRICORN, "Козерог", "♑\uFE0E", "22.12-19.01"),
	Sign(ZodiacSign.AQUARIUS, "Водолей", "♒\uFE0E", "20.01-18.02"),
	Sign(ZodiacSign.PISCES, "Рыбы", "♓\uFE0E", "19.02-20.03")
)

fun CompatLevel.toColor(): Color {
	return when (this) {
		CompatLevel.IDEAL -> Color(0xFF007512)
		CompatLevel.HIGH -> Color(0xFF3CB801)
		CompatLevel.NORMAL -> Color(0xFFC8E538)
		CompatLevel.ACCEPTABLE -> Color(0xFFFFE417)
		CompatLevel.LOW -> Color(0xFFFF8800)
		CompatLevel.VERY_LOW -> Color(0xFFE60000)
	}
}

fun CompatLevel.toTitle(): String {
	return when (this) {
		CompatLevel.IDEAL -> "Идеальная совместимость"
		CompatLevel.HIGH -> "Высокая совместимость"
		CompatLevel.NORMAL -> "Нормальная совместимость"
		CompatLevel.ACCEPTABLE -> "Приемлемая совместимость"
		CompatLevel.LOW -> "Низкая совместимость"
		CompatLevel.VERY_LOW -> "Очень низкая совместимость"
	}
}
/*
fun Gender.toColor(): Color {
	return when(this) {
		Gender.MALE -> Color(0xFF72C1FF)
		Gender.FEMALE -> Color(0xFFFF88B3)
	}
}
*/

fun Gender.toColor(): Color {
	return when(this) {
		Gender.MALE -> Color(0xFF86C7FF)
		Gender.FEMALE -> Color(0xFFFFB0D0)
	}
}

val signBackgroundColorTop = Color(0xFFBA86FF)
val signBackgroundColorBottom = Color(0xFF9541FF)

val ColorScheme.primaryBrighter: Color
	@Composable
	get() = if (isSystemInDarkTheme()) {
		// В темной теме primary и так достаточно светлый, оставляем как есть
		primary
	} else {
		// В светлой теме немного осветляем primary
		lerp(
			start = primary,
			stop = primaryContainer,
			fraction = 0.25f
		)
	}

val ColorScheme.border: Color
	@Composable
	get() = if (isSystemInDarkTheme()) outline else inversePrimary
