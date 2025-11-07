package com.boilermonitor.app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputTemp = findViewById<EditText>(R.id.input_temp)
        val inputSpray = findViewById<EditText>(R.id.input_spray)
        val btnCalc = findViewById<Button>(R.id.btn_calc)
        val outputResult = findViewById<TextView>(R.id.output_result)

        btnCalc.setOnClickListener {
            val temp = inputTemp.text.toString().toDoubleOrNull()
            val spray = inputSpray.text.toString().toDoubleOrNull()

            if (temp == null || spray == null) {
                outputResult.text = "⚠️ Please enter valid numbers!"
                return@setOnClickListener
            }

            val newTemp = calculateSuperheat(temp, spray)
            outputResult.text = "New Superheat Temperature: %.2f °C".format(newTemp)
        }
    }

    private fun calculateSuperheat(temp: Double, sprayPercent: Double): Double {
        val reduction = temp * (sprayPercent * 0.008)
        return temp - reduction
    }
}
