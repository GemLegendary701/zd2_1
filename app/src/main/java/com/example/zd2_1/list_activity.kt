package com.example.zd2_1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.zd2_1.database.AppDatabase
import model.StepData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ListActivity : AppCompatActivity() {
    private lateinit var emptyText: TextView
    private lateinit var historyList: RecyclerView
    private lateinit var clearAllButton: Button
    private lateinit var stepRepository: StepRepository
    private lateinit var adapter: StepAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.list_activity)

        val database = AppDatabase.getInstance(this)
        stepRepository = StepRepository(database.stepDao())

        emptyText = findViewById(R.id.empty_text)
        historyList = findViewById(R.id.history_list)
        clearAllButton = findViewById(R.id.clear_all_button)

        setupRecyclerView()
        setupClickListeners()
        loadStepsData()
    }

    private fun setupRecyclerView() {
        adapter = StepAdapter(emptyList()) { step ->
            deleteStep(step)
        }
        historyList.layoutManager = LinearLayoutManager(this)
        historyList.adapter = adapter
    }

    private fun setupClickListeners() {
        clearAllButton.setOnClickListener {
            clearAllData()
        }
    }

    private fun loadStepsData() {
        CoroutineScope(Dispatchers.IO).launch {
            stepRepository.getAllSteps().collect { steps ->
                runOnUiThread {
                    if (steps.isEmpty()) {
                        emptyText.visibility = android.view.View.VISIBLE
                        historyList.visibility = android.view.View.GONE
                        clearAllButton.visibility = android.view.View.GONE
                    } else {
                        emptyText.visibility = android.view.View.GONE
                        historyList.visibility = android.view.View.VISIBLE
                        clearAllButton.visibility = android.view.View.VISIBLE
                        adapter.updateData(steps)
                    }
                }
            }
        }
    }

    private fun deleteStep(step: StepData) {
        CoroutineScope(Dispatchers.IO).launch {
            stepRepository.deleteStep(step)
            runOnUiThread {
                Toast.makeText(this@ListActivity, "Запись удалена", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun clearAllData() {
        CoroutineScope(Dispatchers.IO).launch {
            stepRepository.deleteAllSteps()
            runOnUiThread {
                Toast.makeText(this@ListActivity, "Все данные удалены", Toast.LENGTH_SHORT).show()
                emptyText.visibility = android.view.View.VISIBLE
                historyList.visibility = android.view.View.GONE
                clearAllButton.visibility = android.view.View.GONE
            }
        }
    }
}