package com.example.m07_bouncegravity

import com.example.m07_bouncegravity.GravityView
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(GravityView(this))
    }
}