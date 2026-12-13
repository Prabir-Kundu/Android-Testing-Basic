package com.prabirkundu.androidtestingbasic


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FirstActivity : AppCompatActivity() {
    lateinit var edtTitle: EditText
    lateinit var edtDesc: EditText
    lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_first)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initView()
    }

    private fun initView() {
        edtTitle = findViewById<EditText>(R.id.edtTitle)
        edtDesc = findViewById<EditText>(R.id.edtDesc)
        btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val intent = Intent(this@FirstActivity, SecondActivity::class.java)
            intent.putExtra("TITLE", edtTitle.text.toString())
            intent.putExtra("DESC", edtDesc.text.toString())
            startActivity(intent)
        }
    }
}