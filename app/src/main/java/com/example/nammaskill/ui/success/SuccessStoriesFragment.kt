package com.example.nammaskill.ui.success

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nammaskill.adapter.SuccessStoryAdapter
import com.example.nammaskill.databinding.FragmentSuccessStoriesBinding
import com.example.nammaskill.model.SuccessStory

class SuccessStoriesFragment : Fragment() {
    private var _binding: FragmentSuccessStoriesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSuccessStoriesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val stories = listOf(
            SuccessStory(1, "Ramesh Kumar", "Placed at Tata Motors", android.R.drawable.ic_menu_gallery),
            SuccessStory(2, "Sunita Devi", "Started own boutique", android.R.drawable.ic_menu_gallery),
            SuccessStory(3, "Arjun Singh", "Mobile Technician at Samsung", android.R.drawable.ic_menu_gallery)
        )

        binding.rvSuccessStories.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSuccessStories.adapter = SuccessStoryAdapter(stories)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
