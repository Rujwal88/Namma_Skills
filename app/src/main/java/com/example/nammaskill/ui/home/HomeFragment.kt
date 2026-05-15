package com.example.nammaskill.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nammaskill.R
import com.example.nammaskill.adapter.CourseAdapter
import com.example.nammaskill.databinding.FragmentHomeBinding
import com.example.nammaskill.model.Course

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val courses = listOf(
            Course(1, "Electrician", "6 Months", "10th Pass", "Bangalore", true, "Technical"),
            Course(2, "Sewing & Tailoring", "3 Months", "8th Pass", "Mysore", false, "Vocational"),
            Course(3, "Mobile Repairing", "4 Months", "10th Pass", "Tumkur", true, "Technical"),
            Course(4, "Basic Coding", "6 Months", "12th Pass", "Online", true, "Digital"),
            Course(5, "Welding", "6 Months", "8th Pass", "Hubli", true, "Technical")
        )

        binding.rvCourses.layoutManager = LinearLayoutManager(requireContext())
        binding.rvCourses.adapter = CourseAdapter(courses) { course ->
            findNavController().navigate(R.id.action_homeFragment_to_courseDetailsFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
