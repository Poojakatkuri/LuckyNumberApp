package com.development.luckynumapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.development.luckynumapp.R
import kotlin.random.Random

class LuckyNumber : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lucky_number)

        val sharebtn: Button = findViewById(R.id.sharebtn)
        val txt: TextView = findViewById(R.id.txt1)
        val luckynumtxt: TextView = findViewById(R.id.luckynumtxt)

        val username = receiveusername()
        txt.text = "Hello $username, your lucky number is"

        val ran = generaterandomnumber()
        luckynumtxt.text = ran.toString()
        sharebtn.setOnClickListener {
            sharedata(username,ran)
        }

    }

    fun receiveusername(): String {
        return intent.getStringExtra("name") ?: "User"
    }

    fun generaterandomnumber(): Int {
        return Random.nextInt(1000)
    }
    //fucniton to share data
    fun sharedata(username : String , num :Int){
        //Implicit Intent
        var i = Intent(Intent.ACTION_SEND)
        i.setType("text/plain")
        i.putExtra(Intent.EXTRA_SUBJECT,"$username is Lucky Today")
        i.putExtra(Intent.EXTRA_TEXT,"His Lucky Number is $num")
        startActivity(i)
    }

}
