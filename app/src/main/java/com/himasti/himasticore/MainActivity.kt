
package com.himasti.himasticore

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.himasti.himasticore.adapter.PengurusAdapter
import com.himasti.himasticore.database.DatabaseHelper
import android.widget.Button
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var rvPengurus: RecyclerView
    private lateinit var tvTotalPengurus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi database
        databaseHelper = DatabaseHelper(this)

        // Menghubungkan komponen layout
        rvPengurus = findViewById(R.id.rvPengurus)
        tvTotalPengurus = findViewById(R.id.tvTotalPengurus)

        val btnTambah = findViewById<Button>(R.id.btnTambah)

        btnTambah.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            startActivity(intent)
        }

        // Mengatur RecyclerView
        rvPengurus.layoutManager = LinearLayoutManager(this)

        // Memuat data
        tampilkanPengurus()
    }

    private fun tampilkanPengurus() {
        val daftarPengurus = databaseHelper.getAllPengurus()

        tvTotalPengurus.text = daftarPengurus.size.toString()

        val adapter = PengurusAdapter(daftarPengurus) { pengurus ->
            val intent = Intent(this, DetailActivity::class.java)

            intent.putExtra("PENGURUS_ID", pengurus.id)

            startActivity(intent)
        }

        rvPengurus.adapter = adapter
    }

    override fun onDestroy() {
        databaseHelper.close()
        super.onDestroy()
    }

    override fun onResume() {
        super.onResume()

        if (::databaseHelper.isInitialized) {
            tampilkanPengurus()
        }
    }
}
