package com.prabirkundu.androidtestingbasic

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class SecondActivity : AppCompatActivity() {
    lateinit var tvTitle : TextView
    lateinit var tvDesc: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initView()
    }

    private fun initView() {
        tvTitle = findViewById<TextView>(R.id.tvTitle)
        tvDesc = findViewById<TextView>(R.id.tvDesc)
        val TITLE = intent.getStringExtra("TITLE")
        val DESC = intent.getStringExtra("DESC")
        tvTitle.setText("Title: "+TITLE)
        tvDesc.setText("Desc: "+ DESC)
    }
}