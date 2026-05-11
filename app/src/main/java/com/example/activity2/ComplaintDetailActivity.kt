package com.example.activity2

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.activity2.databinding.ActivityComplaintDetailBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ComplaintDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityComplaintDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityComplaintDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get data from intent
        val title = intent.getStringExtra("title")
        val studentName = intent.getStringExtra("student_name")
        val rollNumber = intent.getStringExtra("roll_number")
        val category = intent.getStringExtra("category")
        val priority = intent.getStringExtra("priority")
        val description = intent.getStringExtra("description")
        val status = intent.getStringExtra("status")
        val timestamp = intent.getLongExtra("timestamp", 0L)

        // Format date
        val formattedDate = if (timestamp > 0) {
            val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
            sdf.format(Date(timestamp))
        } else {
            "N/A"
        }

        // Display data
        binding.tvDetailTitle.text = title
        binding.tvDetailStudentName.text = "Student Name: $studentName"
        binding.tvDetailRollNumber.text = "Roll Number: $rollNumber"
        binding.tvDetailCategory.text = "Category: $category"
        binding.tvDetailPriority.text = "Priority: $priority"
        binding.tvDetailDescription.text = description
        binding.tvDetailStatus.text = "Status: $status"
        binding.tvDetailDate.text = "Created: $formattedDate"

        // Set priority color
        setPriorityColor(priority)

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setPriorityColor(priority: String?) {
        val color = when (priority) {
            "Urgent" -> Color.parseColor("#D32F2F")
            "High" -> Color.parseColor("#F57C00")
            "Medium" -> Color.parseColor("#FBC02D")
            "Low" -> Color.parseColor("#388E3C")
            else -> Color.BLACK
        }
        binding.tvDetailPriority.setTextColor(color)
    }
}
