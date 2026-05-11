package com.example.activity2

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.activity2.databinding.ActivityComplaintRegistrationBinding
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore

class ComplaintRegistrationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityComplaintRegistrationBinding
    private val db = FirebaseFirestore.getInstance()

    private val categories = arrayOf("IT", "Library", "Transport", "Hostel", "Accounts", "Examination", "Cafeteria", "Administration")
    private val priorities = arrayOf("Low", "Medium", "High", "Urgent")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityComplaintRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinners()

        binding.btnSubmit.setOnClickListener {
            submitComplaint()
        }
    }

    private fun setupSpinners() {
        val categoryAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = categoryAdapter

        val priorityAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, priorities)
        priorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerPriority.adapter = priorityAdapter
    }

    private fun submitComplaint() {
        val name = binding.etStudentName.text.toString().trim()
        val rollNo = binding.etRollNumber.text.toString().trim()
        val title = binding.etTitle.text.toString().trim()
        val category = binding.spinnerCategory.selectedItem.toString()
        val priority = binding.spinnerPriority.selectedItem.toString()
        val description = binding.etDescription.text.toString().trim()

        if (name.isEmpty() || rollNo.isEmpty() || title.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val complaint = hashMapOf(
            "studentName" to name,
            "rollNumber" to rollNo,
            "title" to title,
            "category" to category,
            "priority" to priority,
            "description" to description,
            "status" to "Pending",
            "createdAt" to Timestamp.now()
        )

        db.collection("complaints")
            .add(complaint)
            .addOnSuccessListener {
                Toast.makeText(this, "Complaint Submitted Successfully", Toast.LENGTH_SHORT).show()
                clearForm()
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun clearForm() {
        binding.etStudentName.text?.clear()
        binding.etRollNumber.text?.clear()
        binding.etTitle.text?.clear()
        binding.etDescription.text?.clear()
        binding.spinnerCategory.setSelection(0)
        binding.spinnerPriority.setSelection(0)
    }
}
