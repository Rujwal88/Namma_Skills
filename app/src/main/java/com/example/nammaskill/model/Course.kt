package com.example.nammaskill.model

data class Course(
    val id: Int,
    val title: String,
    val duration: String,
    val eligibility: String,
    val location: String,
    val jobGuarantee: Boolean,
    val category: String
)
