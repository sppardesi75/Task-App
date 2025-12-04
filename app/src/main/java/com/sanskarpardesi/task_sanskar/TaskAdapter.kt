package com.sanskarpardesi.task_sanskar

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private val tasks: MutableList<Task>,
    private val onEditClick: (Task, Int) -> Unit,
    private val onDeleteClick: (Task, Int) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textTaskName: TextView = itemView.findViewById(R.id.textTaskName)
        val imagePriority: ImageView = itemView.findViewById(R.id.imagePriority)
        val imageEdit: ImageView = itemView.findViewById(R.id.imageEdit)
        val imageDelete: ImageView = itemView.findViewById(R.id.imageDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.textTaskName.text = task.name

        // Set priority icon based on task's priority (make sure to provide appropriate drawables)
        if (task.isHighPriority) {
            holder.imagePriority.setImageResource(R.drawable.ic_priority_high)
        } else {
            holder.imagePriority.setImageResource(R.drawable.ic_priority_low)
        }

        // Edit button
        holder.imageEdit.setOnClickListener {
            onEditClick(task, position)
        }

        // Delete button
        holder.imageDelete.setOnClickListener {
            onDeleteClick(task, position)
        }
    }

    override fun getItemCount(): Int = tasks.size

    fun addTask(task: Task) {
        tasks.add(task)
        notifyItemInserted(tasks.size - 1)
    }

    fun updateTask(position: Int, updatedTask: Task) {
        tasks[position] = updatedTask
        notifyItemChanged(position)
    }

    fun deleteTask(position: Int) {
        tasks.removeAt(position)
        notifyItemRemoved(position)
    }
}
