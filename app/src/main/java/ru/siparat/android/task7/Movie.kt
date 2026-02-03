package ru.siparat.android.task7

import java.io.Serializable

data class Movie(
    val id: Int,
    val title: String,
    val nameOriginal: String,
    val nameRussian: String,
    val year: Int,
    val premiere: String,
    val genre: List<String>,
    val poster: String,
    val secondPoster: String,
    val alias: String,
    val runtime: Int
) : Serializable