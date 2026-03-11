package com.example.week05_theme_compatibility

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etRollNo: EditText
    private lateinit var etDepartment: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var btnShowProfile: Button
    private lateinit var btnCreateCard: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        etRollNo = findViewById(R.id.etRollNo)
        etDepartment = findViewById(R.id.etDepartment)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        btnShowProfile = findViewById(R.id.btnShowProfile)
        btnCreateCard = findViewById(R.id.btnCreateCard)

        btnShowProfile.setOnClickListener {
            if (validateInputs()) {
                val intent = Intent(this, ProfileActivity::class.java)
                intent.putExtra("name", etName.text.toString().trim())
                intent.putExtra("rollNo", etRollNo.text.toString().trim())
                intent.putExtra("department", etDepartment.text.toString().trim())
                intent.putExtra("email", etEmail.text.toString().trim())
                intent.putExtra("phone", etPhone.text.toString().trim())
                startActivity(intent)
            }
        }

        btnCreateCard.setOnClickListener {
            if (validateInputs()) {
                val student = Student(
                    etName.text.toString().trim(),
                    etRollNo.text.toString().trim(),
                    etDepartment.text.toString().trim(),
                    etEmail.text.toString().trim(),
                    etPhone.text.toString().trim()
                )
                StudentRepository.students.add(student)
                Toast.makeText(this, "Card added successfully", Toast.LENGTH_SHORT).show()
                
                // Optional: Clear fields after adding
                etName.text.clear()
                etRollNo.text.clear()
                etDepartment.text.clear()
                etEmail.text.clear()
                etPhone.text.clear()

                val intent = Intent(this, DynamicCard::class.java)
                startActivity(intent)
            }
        }
    }

    private fun validateInputs(): Boolean {
        val name = etName.text.toString().trim()
        val rollNo = etRollNo.text.toString().trim()
        val department = etDepartment.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()

        if (name.isEmpty()) {
            etName.error = "Name is required"
            etName.requestFocus()
            return false
        }

        if (rollNo.isEmpty()) {
            etRollNo.error = "Roll number is required"
            etRollNo.requestFocus()
            return false
        }

        if (department.isEmpty()) {
            etDepartment.error = "Department is required"
            etDepartment.requestFocus()
            return false
        }

        if (email.isEmpty()) {
            etEmail.error = "Email is required"
            etEmail.requestFocus()
            return false
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Enter a valid email"
            etEmail.requestFocus()
            return false
        }

        if (phone.isEmpty()) {
            etPhone.error = "Phone number is required"
            etPhone.requestFocus()
            return false
        }

        if (phone.length < 11) {
            etPhone.error = "Enter a valid phone number"
            etPhone.requestFocus()
            return false
        }
        return true
    }
}
