package com.example.nammaskill.ui.apply

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.nammaskill.databinding.FragmentApplyBinding
import com.google.firebase.database.FirebaseDatabase

class ApplyFragment : Fragment() {
    private var _binding: FragmentApplyBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentApplyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnSubmit.setOnClickListener {
            saveToFirebase()
        }
    }

    private fun saveToFirebase() {
        val name = binding.etName.text.toString()
        val phone = binding.etPhone.text.toString()
        val district = binding.etDistrict.text.toString()

        if (name.isEmpty() || phone.isEmpty() || district.isEmpty()) {
            Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val database = FirebaseDatabase.getInstance()
        val myRef = database.getReference("applications")
        val applicationId = myRef.push().key

        val applicationData = mapOf(
            "name" to name,
            "phone" to phone,
            "district" to district
        )

        if (applicationId != null) {
            myRef.child(applicationId).setValue(applicationData).addOnSuccessListener {
                Toast.makeText(requireContext(), "Application Submitted Successfully", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
