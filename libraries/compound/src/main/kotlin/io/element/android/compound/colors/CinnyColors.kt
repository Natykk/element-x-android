/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.compound.colors

import androidx.compose.ui.graphics.Color
import io.element.android.compound.tokens.generated.compoundColorsDark
import io.element.android.compound.tokens.generated.compoundColorsLight

/**
 * Cinny palette, applied on top of the Compound semantic tokens.
 *
 * Only the accent family is overridden: every other Compound scale (grays,
 * critical, success...) stays intact, so the app remains accessible and
 * consistent. Source of the values: `src/colors.css.ts` from the Cinny web
 * client (silver theme for light, dark theme for dark).
 */
val cinnyColorsLight = compoundColorsLight.copy(
    // Cinny light primary: #1245A8, container #C4D0E9, onContainer #0D3076.
    bgAccentHovered = Color(0xFF103E97),
    bgAccentPressed = Color(0xFF0F3B8F),
    bgAccentRest = Color(0xFF1245A8),
    bgAccentSelected = Color(0xFFC4D0E9),
    bgAccentSubtle = Color(0xFFC4D0E9),
    bgBadgeAccent = Color(0xFFC4D0E9),
    borderAccentPrimary = Color(0xFF1245A8),
    borderAccentSubtle = Color(0xFFA0B5DC),
    iconAccentPrimary = Color(0xFF1245A8),
    iconAccentTertiary = Color(0xFF1245A8),
    textActionAccent = Color(0xFF1245A8),
    textBadgeAccent = Color(0xFF0D3076),
)

val cinnyColorsDark = compoundColorsDark.copy(
    // Cinny dark primary: #BDB6EC, container #413C65, onContainer #E3E1F7.
    bgAccentHovered = Color(0xFFB2AAE9),
    bgAccentPressed = Color(0xFFADA3E8),
    bgAccentRest = Color(0xFFBDB6EC),
    bgAccentSelected = Color(0xFF413C65),
    bgAccentSubtle = Color(0xFF413C65),
    bgBadgeAccent = Color(0xFF413C65),
    borderAccentPrimary = Color(0xFFBDB6EC),
    borderAccentSubtle = Color(0xFF575086),
    iconAccentPrimary = Color(0xFFBDB6EC),
    iconAccentTertiary = Color(0xFFBDB6EC),
    textActionAccent = Color(0xFFBDB6EC),
    textBadgeAccent = Color(0xFFE3E1F7),
)
