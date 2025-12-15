package com.example.zd2_1.model

data class User(
    val name: String,
    val age: Int,
    val weight: Double,
    val height: Double,
    val dailyGoal: Int = 10000
)