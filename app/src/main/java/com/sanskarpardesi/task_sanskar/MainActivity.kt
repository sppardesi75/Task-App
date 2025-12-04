package com.sanskarpardesi.task_sanskar

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.sanskarpardesi.task_sanskar.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var taskAdapter: TaskAdapter
    private val taskList = mutableListOf<Task>()
    private var editPosition = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set up view binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize RecyclerView and adapter
        taskAdapter = TaskAdapter(
            taskList,
            onEditClick = { task, position -> editTask(task, position) },
            onDeleteClick = { _, position -> deleteTask(position) }
        )

        binding.recyclerViewTasks.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewTasks.adapter = taskAdapter

        // Add Task button listener
        binding.buttonAddTask.setOnClickListener {
            val taskName = binding.editTextTaskName.text.toString().trim()
            val isHighPriority = binding.switchPriority.isChecked

            if (taskName.isNotEmpty()) {
                val newTask = Task(taskName, isHighPriority)
                taskAdapter.addTask(newTask)
                clearForm()
            }
        }

        // Update Task button listener
        binding.buttonUpdateTask.setOnClickListener {
            val taskName = binding.editTextTaskName.text.toString().trim()
            val isHighPriority = binding.switchPriority.isChecked

            if (taskName.isNotEmpty() && editPosition != -1) {
                val updatedTask = Task(taskName, isHighPriority)
                taskAdapter.updateTask(editPosition, updatedTask)
                clearForm()
                toggleUpdateMode(false)
            }
        }
    }

    private fun editTask(task: Task, position: Int) {
        binding.editTextTaskName.setText(task.name)
        binding.switchPriority.isChecked = task.isHighPriority
        editPosition = position
        toggleUpdateMode(true)
    }

    private fun deleteTask(position: Int) {
        taskAdapter.deleteTask(position)
        if (position == editPosition) {
            clearForm()
            toggleUpdateMode(false)
        }
    }

    private fun clearForm() {
        binding.editTextTaskName.text?.clear()
        binding.switchPriority.isChecked = false
    }

    private fun toggleUpdateMode(isEditing: Boolean) {
        if (isEditing) {
            binding.buttonAddTask.isEnabled = false
            binding.buttonUpdateTask.isEnabled = true
        } else {
            editPosition = -1
            binding.buttonAddTask.isEnabled = true
            binding.buttonUpdateTask.isEnabled = false
        }
    }
}
