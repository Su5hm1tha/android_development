package com.example.agecaluculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        var edittext: EditText?=null
        var txtview: TextView?=null
        var btns: Button?=null
        var cur:EditText?=null
        edittext=findViewById(R.id.input)
        txtview=findViewById(R.id.outputtxt)
        btns=findViewById(R.id.btn)
        cur=findViewById(R.id.c)
        btns?.setOnClickListener{
            var temp:String=edittext?.text.toString()
            var temp2:String=cur?.text.toString()
            var num:Int=temp.toInt()
            var res:Int=temp2.toInt()-num
            txtview?.setText("your age is $res");
        }
    }
}