package com.example.week05_theme_compatibility

import java.io.Serializable

data class Student(
    val name: String,
    val rollNo: String,
    val department: String,
    val email: String,
    val phone: String
) : Serializable

object StudentRepository {
    val students = mutableListOf<Student>()
}

