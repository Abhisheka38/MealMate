package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

/**
 * This activity displays the weekly meal planner and handles navigation
 * through the bottom bar.
 */
class MealsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_meals)

        // Find the ImageViews for the navigation icons
        val homeIcon = findViewById<ImageView>(R.id.ivHome)
        val cartIcon = findViewById<ImageView>(R.id.ivCart)
        val chatIcon = findViewById<ImageView>(R.id.ivChat)

        // Set up click listeners for each icon to navigate to the corresponding activity
        homeIcon.setOnClickListener {
            // Navigate to the main activity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        cartIcon.setOnClickListener {
            // Navigate to the grocery list activity
            val intent = Intent(this, GroceryActivity::class.java)
            startActivity(intent)
        }

        chatIcon.setOnClickListener {
            // Navigate to the chat activity
            val intent = Intent(this, ChatActivity::class.java)
            startActivity(intent)
        }
    }
}
