package com.example.myapplication



import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import java.text.NumberFormat
import java.util.Locale

class BillCalculatorActivity : AppCompatActivity() {

    private val fixedCharge = 150.0
    private val unitCost = 29.0
    private val vatRate = 0.15

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bill_calculator)

        val etUnits = findViewById<EditText>(R.id.etUnits)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        val currency = NumberFormat.getCurrencyInstance(Locale("en", "LK"))

        btnCalculate.setOnClickListener {
            val unitsText = etUnits.text.toString().trim()
            if (unitsText.isEmpty()) {
                Toast.makeText(this, "Please enter units used", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val units = unitsText.toDoubleOrNull()
            if (units == null || units < 0) {
                Toast.makeText(this, "Enter a valid positive number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val subtotal = fixedCharge + units * unitCost
            val vat = subtotal * vatRate
            val total = subtotal + vat

            tvResult.text = "LKR " + String.format(Locale.US, "%.2f", total)
        }
    }
}
