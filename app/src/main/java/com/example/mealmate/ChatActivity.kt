package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

/**
 * Main activity for the chat screen.
 * This activity handles the user interface and interactions for the chat.
 */
class ChatActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Link this activity to the XML layout file.
        setContentView(R.layout.activity_chat)

        // Find the ImageViews for the navigation icons
        val homeIcon = findViewById<ImageView>(R.id.ivHome)
        val mealsIcon = findViewById<ImageView>(R.id.ivMeals)
        val cartIcon = findViewById<ImageView>(R.id.ivCart)
        val chatIcon = findViewById<ImageView>(R.id.ivChat)
        val closeButton = findViewById<ImageView>(R.id.close_button)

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

        cartIcon.setOnClickListener {
            // Navigate to the grocery list activity
            val intent = Intent(this, GroceryActivity::class.java)
            startActivity(intent)
        }

        chatIcon.setOnClickListener {
            // Already on chat screen, do nothing or provide feedback
        }

        // Set up a click listener for the close button to navigate to the main activity
        closeButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        // TODO: You will need to add code here to handle the chat functionality,
        // such as setting up the RecyclerView, handling button clicks,
        // and connecting to a backend service for messages.
    }
}
