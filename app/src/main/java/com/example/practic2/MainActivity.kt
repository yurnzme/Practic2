package com.example.emissioncalculator

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textview.MaterialTextView

class MainActivity : AppCompatActivity() {

    // UI елементи
    private lateinit var coalAmountInput: TextInputEditText
    private lateinit var fuelOilAmountInput: TextInputEditText
    private lateinit var naturalGasAmountInput: TextInputEditText
    private lateinit var calculateButton: MaterialButton
    private lateinit var clearButton: MaterialButton

    // Результати
    private lateinit var coalEmissionText: MaterialTextView
    private lateinit var fuelOilEmissionText: MaterialTextView
    private lateinit var naturalGasEmissionText: MaterialTextView
    private lateinit var totalEmissionText: MaterialTextView

    // Константи для розрахунків
    private val coalAshContent = 0.2520
    private val fuelOilAshContent = 0.0015
    private val coalLowerHeatingValue = 20.47
    private val fuelOilLowerHeatingValue = 40.40
    private val gasLowerHeatingValue = 33.08
    private val dustCollectionEfficiency = 0.985

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListeners()
        setDefaultValues()
    }

    private fun initViews() {
        // Ініціалізація полів вводу
        coalAmountInput = findViewById(R.id.coalAmountInput)
        fuelOilAmountInput = findViewById(R.id.fuelOilAmountInput)
        naturalGasAmountInput = findViewById(R.id.naturalGasAmountInput)

        // Ініціалізація кнопок
        calculateButton = findViewById(R.id.calculateButton)
        clearButton = findViewById(R.id.clearButton)

        // Ініціалізація текстів результатів
        coalEmissionText = findViewById(R.id.coalEmissionText)
        fuelOilEmissionText = findViewById(R.id.fuelOilEmissionText)
        naturalGasEmissionText = findViewById(R.id.naturalGasEmissionText)
        totalEmissionText = findViewById(R.id.totalEmissionText)
    }

    private fun setupListeners() {
        calculateButton.setOnClickListener {
            calculateEmissions()
        }

        clearButton.setOnClickListener {
            clearFields()
        }
    }

    private fun setDefaultValues() {
        coalAmountInput.setText("858613.05")
        fuelOilAmountInput.setText("88993.41")
        naturalGasAmountInput.setText("104435.26")
    }

    private fun calculateEmissions() {
        try {
=            val coalAmount = coalAmountInput.text.toString().toDoubleOrNull() ?: 0.0
            val fuelOilAmount = fuelOilAmountInput.text.toString().toDoubleOrNull() ?: 0.0
            val naturalGasAmount = naturalGasAmountInput.text.toString().toDoubleOrNull() ?: 0.0

=            if (coalAmount == 0.0 && fuelOilAmount == 0.0 && naturalGasAmount == 0.0) {
                Toast.makeText(this, "Введіть хоча б одне значення", Toast.LENGTH_SHORT).show()
                return
            }

=            val coalEmissionFactor = (coalAshContent * (1 - dustCollectionEfficiency)) /
                    coalLowerHeatingValue * 1000000
            val coalEnergyContent = coalAmount * coalLowerHeatingValue
            val coalEmission = coalEmissionFactor * coalEnergyContent / 1000000

=            val fuelOilEmissionFactor = (fuelOilAshContent * (1 - dustCollectionEfficiency)) /
                    fuelOilLowerHeatingValue * 1000000
            val fuelOilEnergyContent = fuelOilAmount * fuelOilLowerHeatingValue
            val fuelOilEmission = fuelOilEmissionFactor * fuelOilEnergyContent / 1000000

=            val naturalGasEmission = 0.0

=            val totalEmission = coalEmission + fuelOilEmission + naturalGasEmission

=            coalEmissionText.text = String.format("Викид вугілля: %.2f т", coalEmission)
            fuelOilEmissionText.text = String.format("Викид мазуту: %.2f т", fuelOilEmission)
            naturalGasEmissionText.text = String.format("Викид природного газу: %.2f т", naturalGasEmission)
            totalEmissionText.text = String.format("Загальний викид: %.2f т", totalEmission)

=            Toast.makeText(this, "Розрахунок виконано успішно!", Toast.LENGTH_SHORT).show()

        } catch (e: Exception) {
            Toast.makeText(this, "Помилка розрахунку: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun clearFields() {
        coalAmountInput.text?.clear()
        fuelOilAmountInput.text?.clear()
        naturalGasAmountInput.text?.clear()

        coalEmissionText.text = "Викид вугілля: N/A"
        fuelOilEmissionText.text = "Викид мазуту: N/A"
        naturalGasEmissionText.text = "Викид природного газу: N/A"
        totalEmissionText.text = "Загальний викид: N/A"

        Toast.makeText(this, "Поля очищено", Toast.LENGTH_SHORT).show()
    }
}