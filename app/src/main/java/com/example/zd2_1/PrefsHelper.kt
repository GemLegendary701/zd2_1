package com.example.zd2_1

import android.content.Context
import android.content.SharedPreferences
import com.example.zd2_1.model.User

class PrefsHelper(context: Context) {
    private val sharedPref: SharedPreferences =
        context.getSharedPreferences("step_tracker_prefs", Context.MODE_PRIVATE)

    fun saveUser(user: User) {
        with(sharedPref.edit()) {
            putString("user_name", user.name)
            putInt("user_age", user.age)
            putFloat("user_weight", user.weight.toFloat())
            putFloat("user_height", user.height.toFloat())
            putInt("user_goal", user.dailyGoal)
            apply()
        }
    }

    fun getUser(): User? {
        val name = sharedPref.getString("user_name", null)
        val age = sharedPref.getInt("user_age", -1)
        val weight = sharedPref.getFloat("user_weight", -1f)
        val height = sharedPref.getFloat("user_height", -1f)
        val goal = sharedPref.getInt("user_goal", 10000)

        return if (name != null && age != -1 && weight != -1f && height != -1f) {
            User(name, age, weight.toDouble(), height.toDouble(), goal)
        } else {
            null
        }
    }

    fun isUserLoggedIn(): Boolean = getUser() != null

    fun clearUser() {
        sharedPref.edit().clear().apply()
    }
}