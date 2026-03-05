package com.example.smartcanteen

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val spinnerKelas = findViewById<Spinner>(R.id.spKelas)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)

        // Data Spinner
        val dataKelas = arrayOf(
            "2AEC1",
            "2AEC2",
            "2AEC3",
            "2AEC4"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            dataKelas
        )

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerKelas.adapter = adapter

        btnMasuk.setOnClickListener {

            val nama = etNama.text.toString()
            val nim = etNim.text.toString()
            val kelas = spinnerKelas.selectedItem.toString()

            if (nama.isEmpty() || nim.isEmpty()) {

                Toast.makeText(this,"Data tidak boleh kosong",Toast.LENGTH_SHORT).show()

            } else {

                val intent = Intent(this, MenuActivity::class.java)

                intent.putExtra("nama", nama)
                intent.putExtra("nim", nim)
                intent.putExtra("kelas", kelas)

                startActivity(intent)

            }
        }
    }
}