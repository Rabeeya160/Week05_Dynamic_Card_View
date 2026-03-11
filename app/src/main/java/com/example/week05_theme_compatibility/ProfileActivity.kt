package com.example.week05_theme_compatibility

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvRollNo: TextView
    private lateinit var tvDepartment: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvPhone: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        tvName = findViewById(R.id.tvName)
        tvRollNo = findViewById(R.id.tvRollNo)
        tvDepartment = findViewById(R.id.tvDepartment)
        tvEmail = findViewById(R.id.tvEmail)
        tvPhone = findViewById(R.id.tvPhone)
        btnBack = findViewById(R.id.btnBack)

        val name = intent.getStringExtra("name")
        val rollNo = intent.getStringExtra("rollNo")
        val department = intent.getStringExtra("department")
        val email = intent.getStringExtra("email")
        val phone = intent.getStringExtra("phone")

        tvName.text = "Name: $name"
        tvRollNo.text = "Roll Number: $rollNo"
        tvDepartment.text = "Department: $department"
        tvEmail.text = "Email: $email"
        tvPhone.text = "Phone: $phone"

        btnBack.setOnClickListener {
            finish()
        }
    }
}
