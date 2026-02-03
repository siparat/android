package ru.siparat.android.task4

import java.io.Serializable

data class User(
    val id: Long,
    val name: String,
    val age: Int,
    val email: String,
    val avatarResId: Int
) : Serializable