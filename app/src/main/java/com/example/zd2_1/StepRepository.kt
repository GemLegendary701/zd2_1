package com.example.zd2_1

import model.StepData
import com.example.zd2_1.database.StepDao
import kotlinx.coroutines.flow.Flow

class StepRepository(private val stepDao: StepDao) {

    fun getAllSteps(): Flow<List<StepData>> = stepDao.getAllSteps()

    suspend fun insertStep(stepData: StepData) = stepDao.insertStep(stepData)

    suspend fun deleteStep(stepData: StepData) = stepDao.deleteStep(stepData)

    suspend fun deleteAllSteps() = stepDao.deleteAllSteps()
}