package com.example.zd2_1.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import model.StepData

@Dao
interface StepDao {
    @Query("SELECT * FROM step_data ORDER BY date DESC, time DESC")

    fun getAllSteps(): Flow<List<StepData>>

    @Query("DELETE FROM step_data")
    suspend fun deleteAllSteps()

    @Insert
    suspend fun insertStep(stepData: StepData)

    @Delete
    suspend fun deleteStep(stepData: StepData)
}