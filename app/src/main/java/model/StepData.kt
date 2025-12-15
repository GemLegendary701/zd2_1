package model


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "step_data")
data class StepData(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val steps: Int,
    val distance: Double,
    val calories: Double,
    val date: String,
    val time: String
)