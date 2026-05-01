package com.drift.sleep.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.drift.sleep.R

val CormorantFamily = FontFamily(
    Font(R.font.cormorant_garamond_light, FontWeight.Light),
    Font(R.font.cormorant_garamond_italic, FontWeight.Light, FontStyle.Italic)
)

val InterFamily = FontFamily(
    Font(R.font.inter_light, FontWeight.Light),
    Font(R.font.inter_regular, FontWeight.Normal)
)

val LogoStyle = TextStyle(
    fontFamily = CormorantFamily,
    fontWeight = FontWeight.Light,
    fontSize = 52.sp,
    letterSpacing = (0.4f * 52).sp,
    color = Amber1
)

val DisplayItalicStyle = TextStyle(
    fontFamily = CormorantFamily,
    fontWeight = FontWeight.Light,
    fontStyle = FontStyle.Italic,
    fontSize = 26.sp,
    letterSpacing = (0.01f * 26).sp,
    color = Amber1.copy(alpha = 0.85f)
)

val ShuffleWordStyle = TextStyle(
    fontFamily = CormorantFamily,
    fontWeight = FontWeight.Light,
    fontSize = 44.sp,
    letterSpacing = (0.05f * 44).sp,
    color = Amber1
)

val TagStyle = TextStyle(
    fontFamily = InterFamily,
    fontWeight = FontWeight.Light,
    fontSize = 11.sp,
    letterSpacing = (0.4f * 11).sp,
    color = TextDim
)

val ButtonStyle = TextStyle(
    fontFamily = InterFamily,
    fontWeight = FontWeight.Light,
    fontSize = 11.sp,
    letterSpacing = (0.35f * 11).sp,
    color = TextMain
)

val BodyStyle = TextStyle(
    fontFamily = InterFamily,
    fontWeight = FontWeight.Light,
    fontSize = 13.sp,
    color = TextMain
)
