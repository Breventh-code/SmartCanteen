package com.example.smartcanteen

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val nama = intent.getStringExtra("nama")
        val nim = intent.getStringExtra("nim")
        val menu = intent.getStringExtra("menu")
        val harga = intent.getIntExtra("harga",0)

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvNim = findViewById<TextView>(R.id.tvNim)
        val tvMenu = findViewById<TextView>(R.id.tvMenu)
        val tvHarga = findViewById<TextView>(R.id.tvHarga)

        val etJumlah = findViewById<EditText>(R.id.etJumlah)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)

        tvNama.text = "Nama : $nama"
        tvNim.text = "NIM : $nim"
        tvMenu.text = "Menu : $menu"
        tvHarga.text = "Harga : Rp$harga"

        btnHitung.setOnClickListener {

            val jumlah = etJumlah.text.toString().toInt()

            val total = harga * jumlah

            tvTotal.text = "Total : Rp$total"
        }
    }
}