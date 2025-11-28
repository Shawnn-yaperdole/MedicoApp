package com.example.medicoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
class HealthPersonnelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_health_personnel)

        // Buttons
        val btnPatients = findViewById<Button>(R.id.btnPatients)
        val btnLabResults = findViewById<Button>(R.id.btnLabResults)
        val btnDoctorInfo = findViewById<Button>(R.id.btnDoctorInfo)
        val btnAppointment = findViewById<Button>(R.id.btnAppointment)

        Snackbar.make(
            findViewById(android.R.id.content),
            "LOGGED IN AS HEALTH PERSONNEL",
            Snackbar.LENGTH_LONG
        ).show()

        // Navigation
        btnPatients.setOnClickListener {
            startActivity(Intent(this, PatientsActivity::class.java))
        }

        btnLabResults.setOnClickListener {
            startActivity(Intent(this, LabResultsActivity::class.java))
        }

        btnDoctorInfo.setOnClickListener {
            startActivity(Intent(this, DoctorInfoActivity::class.java))
        }

        btnAppointment.setOnClickListener {
            startActivity(Intent(this, AppointmentActivity::class.java))
        }
    }
}
