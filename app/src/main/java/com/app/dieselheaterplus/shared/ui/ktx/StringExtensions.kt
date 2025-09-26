package com.app.dieselheaterplus.shared.ui.ktx

fun String.asFlagEmoji(): String {
    if (this.length != 2) {
        return ""
    }

    val firstLetter = Character.codePointAt(this, 0) - 0x41 + 0x1F1E6
    val secondLetter = Character.codePointAt(this, 1) - 0x41 + 0x1F1E6

    return String(Character.toChars(firstLetter)) + String(Character.toChars(secondLetter))
}