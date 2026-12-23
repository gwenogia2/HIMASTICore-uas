
package com.himasti.himasticore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.himasti.himasticore.database.DatabaseHelper

class DetailActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper

    private var pengurusId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)


        databaseHelper = DatabaseHelper(this)

        // Mengambil ID pengurus
        pengurusId = intent.getIntExtra("PENGURUS_ID", -1)

        if (pengurusId == -1) {
            Toast.makeText(
                this,
                "Data pengurus tidak ditemukan",
                Toast.LENGTH_SHORT
            ).show()

            finish()
            return
        }

        // Mengatur tombol Edit
        val btnEdit = findViewById<Button>(R.id.btnEdit)

        btnEdit.setOnClickListener {

            val intent = Intent(this, FormActivity::class.java)

            intent.putExtra("PENGURUS_ID", pengurusId)

            startActivity(intent)
        }

        // Mengatur tombol Hapus
        val btnHapus = findViewById<Button>(R.id.btnHapus)

        btnHapus.setOnClickListener {
            tampilkanDialogHapus()
        }
    }

    // Mengambil ulang data setiap halaman ditampilkan
    override fun onResume() {
        super.onResume()

        if (::databaseHelper.isInitialized && pengurusId != -1) {
            tampilkanDetailPengurus()
        }
    }

    private fun tampilkanDetailPengurus() {

        // Mengambil data terbaru dari SQLite
        val pengurus = databaseHelper.getPengurusById(pengurusId)

        if (pengurus == null) {
            Toast.makeText(
                this,
                "Pengurus tidak ditemukan",
                Toast.LENGTH_SHORT
            ).show()

            finish()
            return
        }

        // Menampilkan data pengurus
        findViewById<TextView>(R.id.tvDetailNama).text =
            pengurus.nama

        findViewById<TextView>(R.id.tvDetailJabatan).text =
            pengurus.jabatan

        findViewById<TextView>(R.id.tvDetailNim).text =
            "NIM: ${pengurus.nim}"

        findViewById<TextView>(R.id.tvDetailAngkatan).text =
            "Angkatan: ${pengurus.angkatan}"

        findViewById<TextView>(R.id.tvDetailDivisi).text =
            "Divisi: ${pengurus.divisi}"

        findViewById<TextView>(R.id.tvDetailWhatsapp).text =
            "WhatsApp: ${pengurus.whatsapp}"

        findViewById<TextView>(R.id.tvDetailEmail).text =
            "Email: ${pengurus.email}"

        findViewById<TextView>(R.id.tvDetailStatus).text =
            if (pengurus.statusAktif == 1) {
                "Status: Aktif"
            } else {
                "Status: Tidak Aktif"
            }

        // Membuat inisial otomatis
        val inisial = pengurus.nama
            .split(" ")
            .take(2)
            .mapNotNull { it.firstOrNull()?.toString() }
            .joinToString("")
            .uppercase()

        findViewById<TextView>(R.id.tvDetailInisial).text =
            inisial
    }

    // Menampilkan dialog konfirmasi hapus
    private fun tampilkanDialogHapus() {

        AlertDialog.Builder(this)
            .setTitle("Hapus Data Pengurus")
            .setMessage(
                "Apakah kamu yakin ingin menghapus data pengurus ini?"
            )
            .setPositiveButton("Hapus") { _, _ ->

                val hasil = databaseHelper.deletePengurus(pengurusId)

                if (hasil > 0) {

                    Toast.makeText(
                        this,
                        "Data pengurus berhasil dihapus",
                        Toast.LENGTH_SHORT
                    ).show()

                    // Kembali ke halaman utama
                    finish()

                } else {

                    Toast.makeText(
                        this,
                        "Gagal menghapus data pengurus",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    override fun onDestroy() {
        if (::databaseHelper.isInitialized) {
            databaseHelper.close()
        }

        super.onDestroy()
    }
}
