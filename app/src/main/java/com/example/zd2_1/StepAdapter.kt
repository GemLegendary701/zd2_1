package com.example.zd2_1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import model.StepData

class StepAdapter(
    private var steps: List<StepData>,
    private val onDeleteClick: (StepData) -> Unit
) : RecyclerView.Adapter<StepAdapter.StepViewHolder>() {

    class StepViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val dateText: TextView = itemView.findViewById(R.id.date_text)
        val timeText: TextView = itemView.findViewById(R.id.time_text)
        val stepsText: TextView = itemView.findViewById(R.id.steps_text)
        val distanceText: TextView = itemView.findViewById(R.id.distance_text)
        val deleteButton: Button = itemView.findViewById(R.id.delete_button) // меняем на Button
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StepViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_activity, parent, false)
        return StepViewHolder(view)
    }

    override fun onBindViewHolder(holder: StepViewHolder, position: Int) {
        val step = steps[position]
        holder.dateText.text = step.date
        holder.timeText.text = step.time
        holder.stepsText.text = "${step.steps} шагов"
        holder.distanceText.text = "${step.distance} км"
        holder.deleteButton.setOnClickListener {
            onDeleteClick(step)
        }
    }

    override fun getItemCount(): Int = steps.size

    fun updateData(newSteps: List<StepData>) {
        steps = newSteps
        notifyDataSetChanged()
    }
}