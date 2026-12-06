package kr.stonecold.navbarreverse

internal fun reverseNavBarLayout(layout: String): String {
    val groups = layout.split(';')
    if (groups.size != 3) return layout
    val buttons = groups.flatMap { it.split(',') }
    fun name(button: String) = button.substringBefore('[').trim()
    if (buttons.count { name(it) == "back" } != 1 || buttons.count { name(it) == "recent" } != 1) return layout
    return groups.joinToString(";") { group ->
        group.split(',').joinToString(",") { button ->
            when (name(button)) {
                "back" -> button.replaceFirst("back", "recent")
                "recent" -> button.replaceFirst("recent", "back")
                else -> button
            }
        }
    }
}
