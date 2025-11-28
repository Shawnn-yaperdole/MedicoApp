package com.example.medicoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

class PatientDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_patient_dashboard)

        val btnPrescription = findViewById<Button>(R.id.btnPrescription)
        val btnHealthCondition = findViewById<Button>(R.id.btnHealthCondition)
        val btnMedicalCert = findViewById<Button>(R.id.btnMedicalCert)
        val btnAppointment = findViewById<Button>(R.id.btnPatientApp)

        Snackbar.make(
            findViewById(android.R.id.content),
            "LOGGED IN AS PATIENT",
            Snackbar.LENGTH_LONG
        ).show()

        btnPrescription.setOnClickListener {
            startActivity(Intent(this, MedicinePrescription::class.java))
        }

        btnHealthCondition.setOnClickListener {
            startActivity(Intent(this, HealthCondition::class.java))
        }

        btnMedicalCert.setOnClickListener {
            startActivity(Intent(this, MedicalCert::class.java))
        }

        btnAppointment.setOnClickListener {
            startActivity(Intent(this, PatientAppointment::class.java))
        }
    }
}
