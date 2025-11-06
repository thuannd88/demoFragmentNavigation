package com.example.demofragmentnavigation

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.findNavController

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var btnList = findViewById<Button>(R.id.btnShowList)
        val navController = findNavController(R.id.fragmentView)

        btnList.setOnClickListener {
            navController.navigate(R.id.action_detailFragment_to_listItemFragment)
            //supportFragmentManager.beginTransaction().replace(R.id.fragmentView, ListItemFragment()).commit()
        }
        var btnDetail = findViewById<Button>(R.id.btnShowDetail)
        btnDetail.setOnClickListener {
            //supportFragmentManager.beginTransaction().replace(R.id.fragmentView, DetailFragment()).commit()
        }

    }
}