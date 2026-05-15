package com.example.nammaskill.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.nammaskill.databinding.ItemSuccessStoryBinding
import com.example.nammaskill.model.SuccessStory

class SuccessStoryAdapter(
    private val stories: List<SuccessStory>
) : RecyclerView.Adapter<SuccessStoryAdapter.SuccessViewHolder>() {

    class SuccessViewHolder(val binding: ItemSuccessStoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SuccessViewHolder {
        val binding = ItemSuccessStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SuccessViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SuccessViewHolder, position: Int) {
        val story = stories[position]
        holder.binding.tvStudentName.text = story.studentName
        holder.binding.tvJobObtained.text = story.jobObtained
        holder.binding.ivStudent.setImageResource(story.imageResId)
    }

    override fun getItemCount() = stories.size
}
