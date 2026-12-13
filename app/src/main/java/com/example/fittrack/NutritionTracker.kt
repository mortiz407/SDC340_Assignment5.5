package com.example.fittrack

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class NutritionTracker : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nutrition_tracker)

        val spinnerBreakfast = findViewById<Spinner>(R.id.spinnerBreakfast)
        val spinnerLunch = findViewById<Spinner>(R.id.spinnerLunch)
        val spinnerDinner = findViewById<Spinner>(R.id.spinnerDinner)
        val spinnerSnacks = findViewById<Spinner>(R.id.spinnerSnacks)

        val etBreakfast = findViewById<EditText>(R.id.etBreakfastCalories)
        val etLunch = findViewById<EditText>(R.id.etLunchCalories)
        val etDinner = findViewById<EditText>(R.id.etDinnerCalories)
        val etSnacks = findViewById<EditText>(R.id.etSnacksCalories)
        val btnSaveNutrition = findViewById<Button>(R.id.btnSaveNutrition)

        setupFoodSpinner(spinnerBreakfast, etBreakfast)
        setupFoodSpinner(spinnerLunch, etLunch)
        setupFoodSpinner(spinnerDinner, etDinner)
        setupFoodSpinner(spinnerSnacks, etSnacks)

        val dailyGoal = intent.getIntExtra("CURRENT_GOAL", 2200)

        btnSaveNutrition.setOnClickListener {
            val breakfastCal = etBreakfast.text.toString().toIntOrNull() ?: 0
            val lunchCal = etLunch.text.toString().toIntOrNull() ?: 0
            val dinnerCal = etDinner.text.toString().toIntOrNull() ?: 0
            val snacksCal = etSnacks.text.toString().toIntOrNull() ?: 0

            val totalFoodCalories = breakfastCal + lunchCal + dinnerCal + snacksCal

            val prefs = getSharedPreferences("FitTrackPrefs", Context.MODE_PRIVATE)
            prefs.edit().putInt("FOOD_CALORIES", totalFoodCalories).apply()

            Toast.makeText(
                this,
                "Saved $totalFoodCalories kcal of $dailyGoal daily goal",
                Toast.LENGTH_SHORT
            ).show()
            finish()
        }
    }

    private fun setupFoodSpinner(spinner: Spinner, targetEditText: EditText) {
        val foodItems = listOf(
            "Select Food Item",
            "Oatmeal & Eggs (400 kcal)",
            "Chicken & Rice (600 kcal)",
            "Salmon & Veggies (550 kcal)",
            "Protein Shake (200 kcal)"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, foodItems).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, pos: Int, id: Long) {
                when (pos) {
                    1 -> targetEditText.setText("400")
                    2 -> targetEditText.setText("600")
                    3 -> targetEditText.setText("550")
                    4 -> targetEditText.setText("200")
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }
}