package com.example.fittrack

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var txtCalorieStats: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtCalorieStats = findViewById(R.id.txtCalorieStats)
        val btnLogWorkout = findViewById<Button>(R.id.btnLogWorkout)
        val btnLogMeal = findViewById<Button>(R.id.btnLogMeal)
        val btnProfileGoals = findViewById<Button>(R.id.btnProfileGoals)

        btnLogWorkout.setOnClickListener {
            val intent = Intent(this, WorkoutLogger::class.java)
            startActivity(intent)
        }

        btnLogMeal.setOnClickListener {
            val intent = Intent(this, NutritionTracker::class.java)
            intent.putExtra("CURRENT_GOAL", getSavedGoal())
            startActivity(intent)
        }

        btnProfileGoals.setOnClickListener {
            val intent = Intent(this, ProfileGoals::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        updateDashboardSummary()
    }

    private fun getSavedGoal(): Int {
        val prefs = getSharedPreferences("FitTrackPrefs", Context.MODE_PRIVATE)
        return prefs.getInt("CALORIE_GOAL", 2200)
    }

    private fun updateDashboardSummary() {
        val prefs = getSharedPreferences("FitTrackPrefs", Context.MODE_PRIVATE)
        val goal = prefs.getInt("CALORIE_GOAL", 2200)
        val food = prefs.getInt("FOOD_CALORIES", 0)
        val burned = prefs.getInt("BURNED_CALORIES", 0)
        val remaining = goal - food + burned

        val fmt = NumberFormat.getNumberInstance(Locale.US)
        txtCalorieStats.text = "${fmt.format(goal)} Goal | ${fmt.format(food)} Food\n" +
                "${fmt.format(burned)} Burned | ${fmt.format(remaining)} Remaining"
    }
}