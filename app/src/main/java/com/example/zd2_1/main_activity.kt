package com.example.zd2_1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.example.zd2_1.database.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var addButton: Button
    private lateinit var historyButton: Button
    private lateinit var logoutButton: Button
    private lateinit var userName: TextView
    private lateinit var stepsValue: TextView
    private lateinit var distanceValue: TextView
    private lateinit var caloriesValue: TextView
    private lateinit var prefsHelper: PrefsHelper
    private lateinit var stepRepository: StepRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_activity)

        prefsHelper = PrefsHelper(this)
        val database = AppDatabase.getInstance(this)
        stepRepository = StepRepository(database.stepDao())

        addButton = findViewById(R.id.add_button)
        historyButton = findViewById(R.id.history_button)
        logoutButton = findViewById(R.id.logout_button)
        userName = findViewById(R.id.user_name)
        stepsValue = findViewById(R.id.steps_value)
        distanceValue = findViewById(R.id.distance_value)
        caloriesValue = findViewById(R.id.calories_value)

        val user = prefsHelper.getUser()
        user?.let {
            userName.text = it.name
        }

        setupClickListeners()
        loadTodayStats()
    }

    private fun setupClickListeners() {
        addButton.setOnClickListener {
            val intent = Intent(this, InputActivity::class.java)
            startActivity(intent)
        }

        historyButton.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            startActivity(intent)
        }

        logoutButton.setOnClickListener {
            logout()
        }
    }

    private fun logout() {
        prefsHelper.clearUser()

        val intent = Intent(this, WelcomeActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun loadTodayStats() {
        val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

        CoroutineScope(Dispatchers.IO).launch {
            stepRepository.getAllSteps().collect { allSteps ->
                val todaySteps = allSteps.filter { it.date == currentDate }
                val totalSteps = todaySteps.sumOf { it.steps }
                val totalDistance = todaySteps.sumOf { it.distance }
                val totalCalories = todaySteps.sumOf { it.calories }

                runOnUiThread {
                    stepsValue.text = totalSteps.toString()
                    distanceValue.text = String.format("%.1f км", totalDistance)
                    caloriesValue.text = totalCalories.toInt().toString()
                }
            }
        }
    }
    override fun onResume() {
        super.onResume()
        loadTodayStats()
    }
}