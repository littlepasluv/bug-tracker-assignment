package com.uopeople.bugtracker

import android.os.Bundle
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // We will create this XML file layout later!
        setContentView(R.layout.activity_main)
    }
}