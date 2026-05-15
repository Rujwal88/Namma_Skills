package com.example.nammaskill.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.nammaskill.databinding.ItemCourseBinding
import com.example.nammaskill.model.Course

class CourseAdapter(
    private val courses: List<Course>,
    private val onCourseClick: (Course) -> Unit
) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

    class CourseViewHolder(val binding: ItemCourseBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val binding = ItemCourseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CourseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        val course = courses[position]
        holder.binding.tvCourseTitle.text = course.title
        holder.binding.tvCourseCategory.text = course.category
        holder.binding.tvCourseDuration.text = "Duration: ${course.duration}"
        holder.itemView.setOnClickListener { onCourseClick(course) }
    }

    override fun getItemCount() = courses.size
}
