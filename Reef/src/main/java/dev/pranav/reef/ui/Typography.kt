package dev.pranav.reef.ui

import androidx.compose.material3.Typography as MaterialTypography
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import dev.pranav.reef.R

private val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

private fun googleFont(name: String, weight: FontWeight) = Font(
    googleFont = GoogleFont(name),
    fontProvider = provider,
    weight = weight
)

object Typography {

    /** Warm serif for headings and big numbers. */
    val Heading = FontFamily(
        googleFont("Fraunces", FontWeight.SemiBold),
        googleFont("Fraunces", FontWeight.Bold)
    )

    /** Friendly rounded sans for body text. */
    val Body = FontFamily(
        googleFont("Plus Jakarta Sans", FontWeight.Normal),
        googleFont("Plus Jakarta Sans", FontWeight.Medium),
        googleFont("Plus Jakarta Sans", FontWeight.SemiBold),
        googleFont("Plus Jakarta Sans", FontWeight.Bold)
    )

    /** Old name kept so existing screens get the new heading font. */
    val DMSerif = Heading
}

private val base = MaterialTypography()

val AppTypography = base.copy(
    displayLarge = base.displayLarge.copy(fontFamily = Typography.Heading, fontWeight = FontWeight.SemiBold),
    displayMedium = base.displayMedium.copy(fontFamily = Typography.Heading, fontWeight = FontWeight.SemiBold),
    displaySmall = base.displaySmall.copy(fontFamily = Typography.Heading, fontWeight = FontWeight.SemiBold),
    headlineLarge = base.headlineLarge.copy(fontFamily = Typography.Heading, fontWeight = FontWeight.SemiBold),
    headlineMedium = base.headlineMedium.copy(fontFamily = Typography.Heading, fontWeight = FontWeight.SemiBold),
    headlineSmall = base.headlineSmall.copy(fontFamily = Typography.Heading, fontWeight = FontWeight.SemiBold),
    titleLarge = base.titleLarge.copy(fontFamily = Typography.Body, fontWeight = FontWeight.SemiBold),
    titleMedium = base.titleMedium.copy(fontFamily = Typography.Body, fontWeight = FontWeight.Medium),
    titleSmall = base.titleSmall.copy(fontFamily = Typography.Body, fontWeight = FontWeight.Medium),
    bodyLarge = base.bodyLarge.copy(fontFamily = Typography.Body),
    bodyMedium = base.bodyMedium.copy(fontFamily = Typography.Body),
    bodySmall = base.bodySmall.copy(fontFamily = Typography.Body),
    labelLarge = base.labelLarge.copy(fontFamily = Typography.Body, fontWeight = FontWeight.Medium),
    labelMedium = base.labelMedium.copy(fontFamily = Typography.Body, fontWeight = FontWeight.Medium),
    labelSmall = base.labelSmall.copy(fontFamily = Typography.Body, fontWeight = FontWeight.Medium)
)
