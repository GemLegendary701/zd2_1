package com.example.zd2_1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.zd2_1.database.AppDatabase
import model.StepData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class InputActivity : AppCompatActivity() {
    private lateinit var stepsInput: EditText
    private lateinit var distanceInput: EditText
    private lateinit var caloriesInput: EditText
    private lateinit var saveButton: Button
    private lateinit var stepRepository: StepRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.input_activity)

        val database = AppDatabase.getInstance(this)
        stepRepository = StepRepository(database.stepDao())

        stepsInput = findViewById(R.id.steps_input)
        distanceInput = findViewById(R.id.distance_input)
        caloriesInput = findViewById(R.id.calories_input)
        saveButton = findViewById(R.id.save_button)

        saveButton.setOnClickListener {
            if (validateInput()) {
                saveStepData()
            }
        }
    }

    private fun validateInput(): Boolean {
        val steps = stepsInput.text.toString().trim()

        if (steps.isEmpty() || steps.toIntOrNull() == null) {
            showError("Введите количество шагов")
            return false
        }
        return true
    }

    private fun saveStepData() {
        val steps = stepsInput.text.toString().trim().toInt()
        val distance = distanceInput.text.toString().trim().toDoubleOrNull() ?: 0.0
        val calories = caloriesInput.text.toString().trim().toDoubleOrNull() ?: 0.0
        val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val currentTime = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())

        val stepData = StepData(
            steps = steps,
            distance = distance,
            calories = calories,
            date = currentDate,
            time = currentTime
        )

        CoroutineScope(Dispatchers.IO).launch {
            stepRepository.insertStep(stepData)

            runOnUiThread {
                Toast.makeText(this@InputActivity, "Данные сохранены", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}