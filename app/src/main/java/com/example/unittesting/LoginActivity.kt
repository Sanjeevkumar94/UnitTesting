package com.example.unittesting

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class LoginActivity: AppCompatActivity() {

    lateinit var email: EditText
    lateinit var btn_submit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        email = findViewById(R.id.email)
        btn_submit = findViewById(R.id.btn_submit)

        btn_submit.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java).putExtra("email",email.text.toString()))
        }


    }
}