package com.example.zd2_1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.zd2_1.model.User

class WelcomeActivity : AppCompatActivity() {
    private lateinit var nameInput: EditText
    private lateinit var ageInput: EditText
    private lateinit var weightInput: EditText
    private lateinit var heightInput: EditText
    private lateinit var startButton: Button
    private lateinit var prefsHelper: PrefsHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.welcome_activity)

        prefsHelper = PrefsHelper(this)

        if (prefsHelper.isUserLoggedIn()) {
            startMainActivity()
            return
        }

        nameInput = findViewById(R.id.name_input)
        ageInput = findViewById(R.id.age_input)
        weightInput = findViewById(R.id.weight_input)
        heightInput = findViewById(R.id.height_input)
        startButton = findViewById(R.id.start_button)

        startButton.setOnClickListener {
            if (validateInput()) {
                saveUserData()
                startMainActivity()
            }
        }
    }

    private fun validateInput(): Boolean {
        val name = nameInput.text.toString().trim()
        val age = ageInput.text.toString().trim()
        val weight = weightInput.text.toString().trim()
        val height = heightInput.text.toString().trim()

        if (name.isEmpty()) {
            showError("Введите имя")
            return false
        }
        if (age.isEmpty() || age.toIntOrNull() == null) {
            showError("Введите корректный возраст")
            return false
        }
        if (weight.isEmpty() || weight.toDoubleOrNull() == null) {
            showError("Введите корректный вес")
            return false
        }
        if (height.isEmpty() || height.toDoubleOrNull() == null) {
            showError("Введите корректный рост")
            return false
        }
        return true
    }

    private fun saveUserData() {
        val user = User(
            name = nameInput.text.toString().trim(),
            age = ageInput.text.toString().trim().toInt(),
            weight = weightInput.text.toString().trim().toDouble(),
            height = heightInput.text.toString().trim().toDouble()
        )
        prefsHelper.saveUser(user)
    }

    private fun startMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}