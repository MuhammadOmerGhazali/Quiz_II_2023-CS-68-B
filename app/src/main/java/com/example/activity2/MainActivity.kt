package com.example.activity2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.activity2.databinding.ActivityMainBinding
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ComplaintAdapter
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()

        binding.fabAddComplaint.setOnClickListener {
            startActivity(Intent(this, ComplaintRegistrationActivity::class.java))
        }

        fetchComplaints()
    }

    private fun setupRecyclerView() {
        adapter = ComplaintAdapter(emptyList()) { complaint ->
            val intent = Intent(this, ComplaintDetailActivity::class.java).apply {
                putExtra("title", complaint.title)
                putExtra("student_name", complaint.studentName)
                putExtra("roll_number", complaint.rollNumber)
                putExtra("category", complaint.category)
                putExtra("priority", complaint.priority)
                putExtra("description", complaint.description)
                putExtra("status", complaint.status)
                putExtra("timestamp", complaint.createdAt?.toDate()?.time ?: 0L)
            }
            startActivity(intent)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun fetchComplaints() {
        db.collection("complaints")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { value, error ->
                if (error != null) {
                    Toast.makeText(this, "Error fetching complaints: ${error.message}", Toast.LENGTH_SHORT).show()
                    return@addSnapshotListener
                }

                val complaintList = mutableListOf<Complaint>()
                value?.forEach { doc ->
                    val complaint = doc.toObject(Complaint::class.java)
                    complaint.id = doc.id
                    complaintList.add(complaint)
                }

                if (complaintList.isEmpty()) {
                    binding.emptyTextView.visibility = View.VISIBLE
                    binding.recyclerView.visibility = View.GONE
                } else {
                    binding.emptyTextView.visibility = View.GONE
                    binding.recyclerView.visibility = View.VISIBLE
                    adapter.updateData(complaintList)
                }
            }
    }
}
