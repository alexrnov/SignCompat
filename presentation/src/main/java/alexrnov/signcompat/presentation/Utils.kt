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
import androidx.compose.ui.res.stringResource

@Composable
fun getZodiacSigns() = listOf(
	Sign(ZodiacSign.ARIES,	stringResource(R.string.aries), "♈\uFE0E", "21.03-19.04"),
	Sign(ZodiacSign.TAURUS, stringResource(R.string.taurus), "♉\uFE0E", "20.04-20.05"),
	Sign(ZodiacSign.GEMINI, stringResource(R.string.gemini), "♊\uFE0E", "21.05-20.06"),
	Sign(ZodiacSign.CANCER, stringResource(R.string.cancer), "♋\uFE0E", "21.06-22.07"),
	Sign(ZodiacSign.LEO, stringResource(R.string.leo), "♌\uFE0E", "23.07-22.08"),
	Sign(ZodiacSign.VIRGO, stringResource(R.string.virgo), "♍\uFE0E", "23.08-22.09"),
	Sign(ZodiacSign.LIBRA, stringResource(R.string.libra), "♎\uFE0E", "23.09-22.10"),
	Sign(ZodiacSign.SCORPIO, stringResource(R.string.scorpio), "♏\uFE0E", "23.10-21.11"),
	Sign(ZodiacSign.SAGITTARIUS, stringResource(R.string.sagittarius), "♐\uFE0E", "22.11-21.12"),
	Sign(ZodiacSign.CAPRICORN, stringResource(R.string.capricorn), "♑\uFE0E", "22.12-19.01"),
	Sign(ZodiacSign.AQUARIUS, stringResource(R.string.aquarius), "♒\uFE0E", "20.01-18.02"),
	Sign(ZodiacSign.PISCES, stringResource(R.string.pisces), "♓\uFE0E", "19.02-20.03")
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

//val signBackgroundColorTop = Color(0xFFBA86FF)
//val signBackgroundColorBottom = Color(0xFF9541FF)

val signBackgroundColorTop = Color(0xFFDC81FF)
val signBackgroundColorBottom = Color(0xFF5E00CB)

//val signBackgroundColorTop = Color(0xFFBE9DFF)
//val signBackgroundColorBottom = Color(0xFFAD6EFF)

//val signBackgroundColorTop = Color(0xFFCD49FF)
//val signBackgroundColorBottom = Color(0xFF7600FF)

//val signBackgroundColorTop = Color(0xFFDC81FF)
//val signBackgroundColorBottom = Color(0xFF762ECA)

//val signBackgroundColorTop = Color(0xFFDC81FF)
//val signBackgroundColorBottom = Color(0xFF6D20C7)

/*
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
*/

/*
val ColorScheme.primaryBrighter: Color
	@Composable
	get() = if (isSystemInDarkTheme()) {
		Color(0xFFCDCDCD)
	} else {
		Color(0xFF898989)
		//primaryContainer
	}
*/

val ColorScheme.primaryBrighter: Color
	@Composable
	get() = if (isSystemInDarkTheme()) {
		Color(0xFFCDCDCD)
	} else {
		Color(0xFF909090)
		//primaryContainer
	}

val ColorScheme.border: Color
	@Composable
	get() = if (isSystemInDarkTheme()) outline else inversePrimary
