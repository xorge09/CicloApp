package com.example.cilcoapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val TAG = "JORGE"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        Log.i(TAG, "App en OnCreate!")
    }

    override fun onStart(){
        super.onStart()
        Log.i(TAG, "App en OnStart!")
    }

    override fun onResume(){
        super.onResume()
        Log.i(TAG, "App en OnResume!")
    }

    override fun onPause(){
        super.onPause()
        Log.i(TAG, "App en OnPause!")
    }

    override fun onStop(){
        super.onStop()
        Log.i(TAG, "App en OnStop!")
    }

    override fun onDestroy(){
        super.onDestroy()
        Log.i(TAG, "App en OnDestroy!")
    }

    override fun onRestart(){
        super.onRestart()
        Log.i(TAG, "App en OnRestart!")
    }


}