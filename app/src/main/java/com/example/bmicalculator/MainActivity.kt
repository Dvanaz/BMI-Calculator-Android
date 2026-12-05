package com.example.bmicalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Menghubungkan komponen XML
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val tvCategory = findViewById<TextView>(R.id.tvCategory)

        // Tombol Hitung BMI
        btnCalculate.setOnClickListener {

            val weight = etWeight.text.toString()
                .replace(",", ".").toDoubleOrNull()

            val height = etHeight.text.toString()
                .replace(",", ".").toDoubleOrNull()

            // Validasi input
            if (weight == null || weight <= 0) {
                etWeight.error = "Masukkan berat badan yang valid"
                return@setOnClickListener
            }

            if (height == null || height <= 0) {
                etHeight.error = "Masukkan tinggi badan yang valid"
                return@setOnClickListener
            }

            // Konversi tinggi cm menjadi meter
            val heightMeter = height / 100

            // Rumus BMI
            val bmi = weight / (heightMeter * heightMeter)

            // Menampilkan hasil
            tvResult.text = String.format(Locale.US, "%.1f", bmi)

            // Menentukan kategori BMI
            val category = when {
                bmi < 18.5 -> "Berat Badan Kurang"
                bmi < 25.0 -> "Berat Badan Normal"
                bmi < 30.0 -> "Berat Badan Berlebih"
                else -> "Obesitas"
            }

            tvCategory.text = category
        }

        // Tombol Reset
        btnReset.setOnClickListener {

            etWeight.text.clear()
            etHeight.text.clear()

            tvResult.text = "--"
            tvCategory.text = "Silakan masukkan data tubuh kamu"

            etWeight.error = null
            etHeight.error = null
        }
    }
}
