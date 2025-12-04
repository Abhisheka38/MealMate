package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find views
        val tvProgressTitle: TextView = findViewById(R.id.tv_progress_title)
        val tvCaloriesCount: TextView = findViewById(R.id.tv_calories_count)
        val tvProgressMessage: TextView = findViewById(R.id.tv_progress_message)
        val pbFat: ProgressBar = findViewById(R.id.pb_fat)
        val pbProtein: ProgressBar = findViewById(R.id.pb_protein)
        val pbCarbs: ProgressBar = findViewById(R.id.pb_carbs)
        val ivUserIcon: ImageView = findViewById(R.id.iv_user_icon) // Added this line

        // Find navigation bar items
        val ivHome: ImageView = findViewById(R.id.ivHome)
        val ivMeals: ImageView = findViewById(R.id.ivMeals)
        val ivCart: ImageView = findViewById(R.id.ivCart)
        val ivChat: ImageView = findViewById(R.id.ivChat)

        // --- Set up dummy data and functionality ---

        // Update the progress card with dynamic data
        // In a real app, this data would come from a database or API
        val dailyCalories = 1284
        val fatProgress = 29
        val proteinProgress = 65
        val carbsProgress = 85

        tvCaloriesCount.text = dailyCalories.toString()
        pbFat.progress = fatProgress
        pbProtein.progress = proteinProgress
        pbCarbs.progress = carbsProgress

        // Update the progress message based on some condition
        if (dailyCalories > 1500) {
            tvProgressMessage.text = "You've exceeded your daily goal. Great job!"
        } else {
            tvProgressMessage.text = "Keep the pace! You're doing great."
        }

        // Set up click listener for the user icon
        ivUserIcon.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        // Set up click listeners for the bottom navigation bar
        ivHome.setOnClickListener {
            // Handle Home click
            // Example: navigate to the home screen
        }

        ivMeals.setOnClickListener {
            startActivity(Intent(this, MealsActivity::class.java))
        }

        ivCart.setOnClickListener {
            startActivity(Intent(this, GroceryActivity::class.java))
        }

        ivChat.setOnClickListener {
            startActivity(Intent(this, ChatActivity::class.java))
        }
    }
}
