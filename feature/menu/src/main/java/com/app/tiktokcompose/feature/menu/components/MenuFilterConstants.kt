package com.app.tiktokcompose.feature.menu.components

object MenuFilterConstants {
    val genres = listOf(
        "комедия" to "Комедия",
        "драма" to "Драма",
        "боевик" to "Боевик",
        "триллер" to "Триллер",
        "фантастика" to "Фантастика",
        "ужасы" to "Ужасы",
        "мультфильм" to "Мультфильм"
    )

    val yearRanges = listOf(
        "2024-2026" to "2024–2026",
        "2020-2023" to "2020–2023",
        "2010-2019" to "2010–2019",
        "2000-2009" to "2000–2009",
        "1890-1999" to "до 2000"
    )

    val sortFields = listOf(
        null to "По умолчанию",
        "rating.kp" to "По рейтингу (КП)",
        "year" to "По году",
        "name" to "По названию"
    )

    val categories = listOf(
        "Фильмы" to "Фильмы",
        "Сериалы" to "Сериалы",
        "Онлайн-кинотеатр" to "Онлайн-кинотеатр",
        "Премии" to "Премии",
        "Сборы" to "Сборы"
    )
}
