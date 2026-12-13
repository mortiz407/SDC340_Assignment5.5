package com.example.fittrack

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileGoals : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_goals)

        val etCurrentWeight = findViewById<EditText>(R.id.etCurrentWeight)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val rgFitnessGoal = findViewById<RadioGroup>(R.id.rgFitnessGoal)
        val rbCutWeight = findViewById<RadioButton>(R.id.rbCutWeight)
        val rbMaintainWeight = findViewById<RadioButton>(R.id.rbMaintainWeight)
        val rbLeanBulk = findViewById<RadioButton>(R.id.rbLeanBulk)
        val btnCalculateSave = findViewById<Button>(R.id.btnCalculateSaveGoals)

        val prefs = getSharedPreferences("FitTrackPrefs", Context.MODE_PRIVATE)

        val savedWeight = prefs.getFloat("USER_WEIGHT", 0f)
        val savedHeight = prefs.getFloat("USER_HEIGHT", 0f)
        if (savedWeight > 0f) etCurrentWeight.setText(savedWeight.toString())
        if (savedHeight > 0f) etHeight.setText(savedHeight.toString())

        btnCalculateSave.setOnClickListener {
            val weight = etCurrentWeight.text.toString().toDoubleOrNull()
            val height = etHeight.text.toString().toDoubleOrNull()

            if (weight == null || height == null || weight <= 0 || height <= 0) {
                Toast.makeText(this, "Please enter valid weight and height", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (rgFitnessGoal.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Please select a fitness goal", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val maintenanceCalories = (weight * 13.0) + (height * 5.0)

            val targetCalories = when (rgFitnessGoal.checkedRadioButtonId) {
                rbCutWeight.id -> (maintenanceCalories - 500).toInt()
                rbMaintainWeight.id -> maintenanceCalories.toInt()
                rbLeanBulk.id -> (maintenanceCalories + 350).toInt()
                else -> 2200
            }

            prefs.edit()
                .putFloat("USER_WEIGHT", weight.toFloat())
                .putFloat("USER_HEIGHT", height.toFloat())
                .putInt("CALORIE_GOAL", targetCalories)
                .apply()

            Toast.makeText(this, "New Daily Goal: $targetCalories kcal", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}