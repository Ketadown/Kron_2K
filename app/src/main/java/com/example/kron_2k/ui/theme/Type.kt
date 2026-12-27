package com.example.kron_2k.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.kron_2k.R

val KronFontFamily = FontFamily(
    Font(R.font.google_sans_flex_regular, FontWeight.Normal),
    Font(R.font.google_sans_flex_medium, FontWeight.Medium),
    Font(R.font.google_sans_flex_semibold, FontWeight.SemiBold),
    Font(R.font.google_sans_flex_bold, FontWeight.Bold),
    Font(R.font.google_sans_flex_extrabold, FontWeight.ExtraBold)
)

private val base = Typography()

val Typography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = KronFontFamily),
    displayMedium = base.displayMedium.copy(fontFamily = KronFontFamily),
    displaySmall = base.displaySmall.copy(fontFamily = KronFontFamily),
    headlineLarge = base.headlineLarge.copy(fontFamily = KronFontFamily),
    headlineMedium = base.headlineMedium.copy(fontFamily = KronFontFamily),
    headlineSmall = base.headlineSmall.copy(fontFamily = KronFontFamily),
    titleLarge = base.titleLarge.copy(fontFamily = KronFontFamily),
    titleMedium = base.titleMedium.copy(fontFamily = KronFontFamily),
    titleSmall = base.titleSmall.copy(fontFamily = KronFontFamily),
    bodyLarge = base.bodyLarge.copy(fontFamily = KronFontFamily),
    bodyMedium = base.bodyMedium.copy(fontFamily = KronFontFamily),
    bodySmall = base.bodySmall.copy(fontFamily = KronFontFamily),
    labelLarge = base.labelLarge.copy(fontFamily = KronFontFamily),
    labelMedium = base.labelMedium.copy(fontFamily = KronFontFamily),
    labelSmall = base.labelSmall.copy(fontFamily = KronFontFamily)
)
