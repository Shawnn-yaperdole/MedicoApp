package com.example.medicoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Existing Health Personnel Button
        val healthButton = findViewById<Button>(R.id.btnHealthPersonnel)
        healthButton.setOnClickListener {
            Snackbar.make(it, "Logging in as Health Personnel...", Snackbar.LENGTH_LONG).show()

            val intent = Intent(this, HealthPersonnelActivity::class.java)
            startActivity(intent)
        }

        // NEW Patient Button
        val patientButton = findViewById<Button>(R.id.btnPatient)
        patientButton.setOnClickListener {
            Snackbar.make(it, "Logging in as Patient...", Snackbar.LENGTH_LONG).show()

            val intent = Intent(this, PatientDashboardActivity::class.java)
            startActivity(intent)
        }
    }
}
