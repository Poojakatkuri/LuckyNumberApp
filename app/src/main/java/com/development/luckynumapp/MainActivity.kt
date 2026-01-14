package com.development.luckynumapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val b1 : Button = findViewById(R.id.btn)
        val txt : TextView = findViewById(R.id.textview)
        val edttxt : EditText = findViewById(R.id.edt)
        b1.setOnClickListener(){
            var username = edttxt.text.toString()
            //to pass the name to luckynumber activity
            var i = Intent(this, LuckyNumber::class.java)
            i.putExtra("name",username)
            startActivity(i)
        }

    }
}