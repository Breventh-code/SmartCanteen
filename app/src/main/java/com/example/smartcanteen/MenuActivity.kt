package com.example.smartcanteen

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val nama = intent.getStringExtra("nama")
        val nim = intent.getStringExtra("nim")

        val btnNasi = findViewById<Button>(R.id.btnNasi)
        val btnMie = findViewById<Button>(R.id.btnMie)
        val btnAyam = findViewById<Button>(R.id.btnAyam)

        btnNasi.setOnClickListener {
            bukaDetail(nama,nim,"Nasi Goreng",15000)
        }

        btnMie.setOnClickListener {
            bukaDetail(nama,nim,"Mie Ayam",12000)
        }

        btnAyam.setOnClickListener {
            bukaDetail(nama,nim,"Ayam Geprek",18000)
        }
    }

    fun bukaDetail(nama:String?, nim:String?, menu:String, harga:Int){

        val intent = Intent(this, DetailActivity::class.java)

        intent.putExtra("nama", nama)
        intent.putExtra("nim", nim)
        intent.putExtra("menu", menu)
        intent.putExtra("harga", harga)

        startActivity(intent)
    }
}