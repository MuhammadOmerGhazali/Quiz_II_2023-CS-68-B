package com.example.activity2

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ComplaintAdapter(
    private var complaints: List<Complaint>,
    private val onItemClick: (Complaint) -> Unit
) : RecyclerView.Adapter<ComplaintAdapter.ComplaintViewHolder>() {

    class ComplaintViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvStudentName: TextView = view.findViewById(R.id.tvStudentName)
        val tvRollNumber: TextView = view.findViewById(R.id.tvRollNumber)
        val tvCategory: TextView = view.findViewById(R.id.tvCategory)
        val tvPriority: TextView = view.findViewById(R.id.tvPriority)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComplaintViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_complaint, parent, false)
        return ComplaintViewHolder(view)
    }

    override fun onBindViewHolder(holder: ComplaintViewHolder, position: Int) {
        val complaint = complaints[position]
        holder.tvTitle.text = complaint.title
        holder.tvStudentName.text = "Student: ${complaint.studentName}"
        holder.tvRollNumber.text = "Roll No: ${complaint.rollNumber}"
        holder.tvCategory.text = "Category: ${complaint.category}"
        holder.tvPriority.text = complaint.priority

        // Set priority color
        val priorityColor = when (complaint.priority) {
            "Urgent" -> Color.parseColor("#D32F2F")
            "High" -> Color.parseColor("#F57C00")
            "Medium" -> Color.parseColor("#FBC02D")
            "Low" -> Color.parseColor("#388E3C")
            else -> Color.BLACK
        }
        holder.tvPriority.setTextColor(priorityColor)

        holder.itemView.setOnClickListener { onItemClick(complaint) }
    }

    override fun getItemCount() = complaints.size

    fun updateData(newComplaints: List<Complaint>) {
        complaints = newComplaints
        notifyDataSetChanged()
    }
}
