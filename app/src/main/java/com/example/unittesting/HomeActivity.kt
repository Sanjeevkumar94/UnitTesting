package com.example.unittesting

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

       val email = intent.getStringExtra("email")

        findViewById<TextView>(R.id.tv_home).text = "Your email is $email"

    }
}