package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

/**
 * The main activity for the grocery list screen.
 * This activity handles the user interface and interactions for the grocery list
 * and navigation through the bottom bar.
 */
class GroceryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_grocery)

        // Find the ImageViews for the navigation icons
        val homeIcon = findViewById<ImageView>(R.id.ivHome)
        val mealsIcon = findViewById<ImageView>(R.id.ivMeals)
        val chatIcon = findViewById<ImageView>(R.id.ivChat)

        // Set up click listeners for each icon to navigate to the corresponding activity
        homeIcon.setOnClickListener {
            // Navigate to the main activity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        mealsIcon.setOnClickListener {
            // Navigate to the meals activity
            val intent = Intent(this, MealsActivity::class.java)
            startActivity(intent)
        }

        chatIcon.setOnClickListener {
            // Navigate to the chat activity
            val intent = Intent(this, ChatActivity::class.java)
            startActivity(intent)
        }

        // No action needed for the Cart icon, as we are already on this screen.
    }
}
