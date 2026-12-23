
package com.himasti.himasticore

import android.os.Bundle
import android.widget.*
import android.database.sqlite.SQLiteConstraintException
import androidx.appcompat.app.AppCompatActivity
import com.himasti.himasticore.database.DatabaseHelper
import com.himasti.himasticore.model.Pengurus

class FormActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper

    private var pengurusId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        databaseHelper = DatabaseHelper(this)

        // Menghubungkan komponen XML
        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val etAngkatan = findViewById<EditText>(R.id.etAngkatan)
        val etDivisi = findViewById<EditText>(R.id.etDivisi)
        val etJabatan = findViewById<EditText>(R.id.etJabatan)
        val etWhatsapp = findViewById<EditText>(R.id.etWhatsapp)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val cbStatus = findViewById<CheckBox>(R.id.cbStatus)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        // Mengecek apakah form digunakan untuk Edit
        pengurusId = intent.getIntExtra("PENGURUS_ID", -1)

        if (pengurusId != -1) {

            // Mengambil data lama dari SQLite
            val pengurus = databaseHelper.getPengurusById(pengurusId)

            if (pengurus == null) {
                Toast.makeText(
                    this,
                    "Data pengurus tidak ditemukan",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
                return
            }

            // Mengisi form dengan data lama
            etNama.setText(pengurus.nama)
            etNim.setText(pengurus.nim)
            etAngkatan.setText(pengurus.angkatan)
            etDivisi.setText(pengurus.divisi)
            etJabatan.setText(pengurus.jabatan)
            etWhatsapp.setText(pengurus.whatsapp)
            etEmail.setText(pengurus.email)
            cbStatus.isChecked = pengurus.statusAktif == 1

            btnSimpan.text = "Simpan Perubahan"
        }

        // Tombol Simpan
        btnSimpan.setOnClickListener {

            val nama = etNama.text.toString().trim()
            val nim = etNim.text.toString().trim()
            val angkatan = etAngkatan.text.toString().trim()
            val divisi = etDivisi.text.toString().trim()
            val jabatan = etJabatan.text.toString().trim()
            val whatsapp = etWhatsapp.text.toString().trim()
            val email = etEmail.text.toString().trim()

            // Validasi input
            if (
                nama.isEmpty() || nim.isEmpty() ||
                angkatan.isEmpty() || divisi.isEmpty() ||
                jabatan.isEmpty() || whatsapp.isEmpty() ||
                email.isEmpty()
            ) {
                Toast.makeText(
                    this,
                    "Semua data wajib diisi",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Membuat objek Pengurus
            val pengurus = Pengurus(
                id = if (pengurusId != -1) pengurusId else 0,
                nama = nama,
                nim = nim,
                angkatan = angkatan,
                divisi = divisi,
                jabatan = jabatan,
                whatsapp = whatsapp,
                email = email,
                statusAktif = if (cbStatus.isChecked) 1 else 0
            )

            try {

                if (pengurusId == -1) {

                    // CREATE
                    val result = databaseHelper.insertPengurus(pengurus)

                    if (result != -1L) {
                        Toast.makeText(
                            this,
                            "Pengurus berhasil ditambahkan",
                            Toast.LENGTH_SHORT
                        ).show()

                        finish()
                    } else {
                        Toast.makeText(
                            this,
                            "Gagal menambahkan pengurus",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } else {

                    // UPDATE
                    val result = databaseHelper.updatePengurus(pengurus)

                    if (result > 0) {
                        Toast.makeText(
                            this,
                            "Data pengurus berhasil diperbarui",
                            Toast.LENGTH_SHORT
                        ).show()

                        finish()
                    } else {
                        Toast.makeText(
                            this,
                            "Gagal memperbarui data",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

            } catch (e: SQLiteConstraintException) {
                Toast.makeText(
                    this,
                    "NIM sudah digunakan oleh pengurus lain",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onDestroy() {
        if (::databaseHelper.isInitialized) {
            databaseHelper.close()
        }
        super.onDestroy()
    }
}
