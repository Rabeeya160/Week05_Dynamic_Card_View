package com.example.week05_theme_compatibility

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DynamicCard : AppCompatActivity() {
    private lateinit var container: LinearLayout
    private lateinit var btnGoToMain: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dynamic_card)

        container = findViewById(R.id.container)
        btnGoToMain = findViewById(R.id.btnGoToMain)

        displayStudents()

        btnGoToMain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }
    }

    private fun displayStudents() {
        container.removeAllViews()
        val inflater = LayoutInflater.from(this)

        for (student in StudentRepository.students) {
            val cardView = inflater.inflate(R.layout.item_student_card, container, false)
            
            val tvName = cardView.findViewById<TextView>(R.id.tvCardName)
            val tvRollNo = cardView.findViewById<TextView>(R.id.tvCardRollNo)
            val tvDepartment = cardView.findViewById<TextView>(R.id.tvCardDepartment)

            tvName.text = "Name: ${student.name}"
            tvRollNo.text = "Roll No: ${student.rollNo}"
            tvDepartment.text = "Department: ${student.department}"

            container.addView(cardView)
        }
    }
}
