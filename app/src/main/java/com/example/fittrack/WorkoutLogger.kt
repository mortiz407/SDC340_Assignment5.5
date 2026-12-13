package com.example.fittrack

import android.content.Context
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class WorkoutLogger : AppCompatActivity() {

    private var totalBurnedCalories = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_workout_logger)

        val spinnerExercise = findViewById<Spinner>(R.id.spinnerExerciseName)
        val spinnerReps = findViewById<Spinner>(R.id.spinnerReps)
        val spinnerSets = findViewById<Spinner>(R.id.spinnerSets)
        val tableWorkout = findViewById<TableLayout>(R.id.tableTotalWorkout)
        val btnAddExercise = findViewById<Button>(R.id.btnAddExercise)
        val btnSaveWorkout = findViewById<Button>(R.id.btnSaveWorkout)

        val exercises = listOf("Barbell Bench Press", "Squats", "Deadlift", "Pull-Ups", "Running (10 min)")
        val numbers = listOf("1", "2", "3", "4", "5", "8", "10", "12", "15")

        val exerciseAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, exercises).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        spinnerExercise.adapter = exerciseAdapter

        val numberAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, numbers).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        spinnerReps.adapter = numberAdapter
        spinnerSets.adapter = numberAdapter

        val prefs = getSharedPreferences("FitTrackPrefs", Context.MODE_PRIVATE)
        totalBurnedCalories = prefs.getInt("BURNED_CALORIES", 0)

        btnAddExercise.setOnClickListener {
            val exercise = spinnerExercise.selectedItem.toString()
            val reps = spinnerReps.selectedItem.toString().toInt()
            val sets = spinnerSets.selectedItem.toString().toInt()

            val row = TableRow(this).apply {
                setPadding(16, 12, 16, 12)
            }

            val tvEx = TextView(this).apply { text = exercise; textSize = 12f }
            val tvSt = TextView(this).apply { text = sets.toString(); textSize = 12f }
            val tvRp = TextView(this).apply { text = reps.toString(); textSize = 12f }

            row.addView(tvEx)
            row.addView(tvSt)
            row.addView(tvRp)
            tableWorkout.addView(row)

            val caloriesForSet = sets * reps * 5
            totalBurnedCalories += caloriesForSet

            Toast.makeText(this, "Added $exercise (+$caloriesForSet kcal burned)", Toast.LENGTH_SHORT).show()
        }

        btnSaveWorkout.setOnClickListener {
            prefs.edit().putInt("BURNED_CALORIES", totalBurnedCalories).apply()
            Toast.makeText(this, "Workout saved!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}