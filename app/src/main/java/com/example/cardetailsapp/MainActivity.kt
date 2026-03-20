package com.example.cardetailsapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Declare UI elements
    private lateinit var inputCarMake: EditText
    private lateinit var inputCarModel: EditText
    private lateinit var inputYear: EditText
    private lateinit var inputMileage: EditText
    private lateinit var btnProcess: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Initialize UI elements
        inputCarMake = findViewById(R.id.inputCarMake)
        inputCarModel = findViewById(R.id.inputCarModel)
        inputYear = findViewById(R.id.inputYear)
        inputMileage = findViewById(R.id.inputMileage)
        btnProcess = findViewById(R.id.btnProcess)

        // Set up button click listener
        btnProcess.setOnClickListener {
            // Get values from input fields
            val carMake = inputCarMake.text.toString().trim()
            val carModel = inputCarModel.text.toString().trim()
            val yearText = inputYear.text.toString().trim()
            val mileageText = inputMileage.text.toString().trim()

            // Validate inputs
            when {
                carMake.isEmpty() -> {
                    Toast.makeText(this, "Please enter the car make", Toast.LENGTH_SHORT).show()
                    inputCarMake.requestFocus()
                }
                carModel.isEmpty() -> {
                    Toast.makeText(this, "Please enter the car model", Toast.LENGTH_SHORT).show()
                    inputCarModel.requestFocus()
                }
                yearText.isEmpty() -> {
                    Toast.makeText(this, "Please enter the manufacturer year", Toast.LENGTH_SHORT).show()
                    inputYear.requestFocus()
                }
                mileageText.isEmpty() -> {
                    Toast.makeText(this, "Please enter the mileage", Toast.LENGTH_SHORT).show()
                    inputMileage.requestFocus()
                }
                else -> {
                    // All fields are filled, show success message
                    val message = """
                        ✅ Car Details Captured!
                        
                        Make: $carMake
                        Model: $carModel
                        Year: $yearText
                        Mileage: $mileageText km
                    """.trimIndent()

                    Toast.makeText(this, message, Toast.LENGTH_LONG).show()
                }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}