
package com.himasti.himasticore.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.himasti.himasticore.model.Pengurus

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "himasti.db"
        private const val DATABASE_VERSION = 1

        private const val TABLE_PENGURUS = "pengurus"

        private const val COL_ID = "id"
        private const val COL_NAMA = "nama"
        private const val COL_NIM = "nim"
        private const val COL_ANGKATAN = "angkatan"
        private const val COL_DIVISI = "divisi"
        private const val COL_JABATAN = "jabatan"
        private const val COL_WHATSAPP = "whatsapp"
        private const val COL_EMAIL = "email"
        private const val COL_STATUS = "status_aktif"
    }

    // CREATE TABLE
    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_PENGURUS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA TEXT NOT NULL,
                $COL_NIM TEXT NOT NULL UNIQUE,
                $COL_ANGKATAN TEXT NOT NULL,
                $COL_DIVISI TEXT NOT NULL,
                $COL_JABATAN TEXT NOT NULL,
                $COL_WHATSAPP TEXT NOT NULL,
                $COL_EMAIL TEXT NOT NULL,
                $COL_STATUS INTEGER DEFAULT 1
            )
        """.trimIndent()

        db.execSQL(createTable)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PENGURUS")
        onCreate(db)
    }

    // CREATE: Tambah pengurus
    fun insertPengurus(pengurus: Pengurus): Long {
        val db = writableDatabase

        val values = ContentValues().apply {
            put(COL_NAMA, pengurus.nama)
            put(COL_NIM, pengurus.nim)
            put(COL_ANGKATAN, pengurus.angkatan)
            put(COL_DIVISI, pengurus.divisi)
            put(COL_JABATAN, pengurus.jabatan)
            put(COL_WHATSAPP, pengurus.whatsapp)
            put(COL_EMAIL, pengurus.email)
            put(COL_STATUS, pengurus.statusAktif)
        }

        return db.insert(TABLE_PENGURUS, null, values)
    }

    // READ: Ambil seluruh pengurus
    fun getAllPengurus(): ArrayList<Pengurus> {
        val daftarPengurus = ArrayList<Pengurus>()
        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_PENGURUS ORDER BY $COL_NAMA ASC",
            null
        )

        cursor.use {
            while (it.moveToNext()) {
                val pengurus = Pengurus(
                    id = it.getInt(it.getColumnIndexOrThrow(COL_ID)),
                    nama = it.getString(it.getColumnIndexOrThrow(COL_NAMA)),
                    nim = it.getString(it.getColumnIndexOrThrow(COL_NIM)),
                    angkatan = it.getString(it.getColumnIndexOrThrow(COL_ANGKATAN)),
                    divisi = it.getString(it.getColumnIndexOrThrow(COL_DIVISI)),
                    jabatan = it.getString(it.getColumnIndexOrThrow(COL_JABATAN)),
                    whatsapp = it.getString(it.getColumnIndexOrThrow(COL_WHATSAPP)),
                    email = it.getString(it.getColumnIndexOrThrow(COL_EMAIL)),
                    statusAktif = it.getInt(it.getColumnIndexOrThrow(COL_STATUS))
                )

                daftarPengurus.add(pengurus)
            }
        }

        return daftarPengurus
    }

    // UPDATE: Edit data pengurus
    fun updatePengurus(pengurus: Pengurus): Int {
        val db = writableDatabase

        val values = ContentValues().apply {
            put(COL_NAMA, pengurus.nama)
            put(COL_NIM, pengurus.nim)
            put(COL_ANGKATAN, pengurus.angkatan)
            put(COL_DIVISI, pengurus.divisi)
            put(COL_JABATAN, pengurus.jabatan)
            put(COL_WHATSAPP, pengurus.whatsapp)
            put(COL_EMAIL, pengurus.email)
            put(COL_STATUS, pengurus.statusAktif)
        }

        return db.update(
            TABLE_PENGURUS,
            values,
            "$COL_ID = ?",
            arrayOf(pengurus.id.toString())
        )
    }

    // DELETE: Hapus pengurus
    fun deletePengurus(id: Int): Int {
        val db = writableDatabase

        return db.delete(
            TABLE_PENGURUS,
            "$COL_ID = ?",
            arrayOf(id.toString())
        )
    }

    // READ: Ambil satu pengurus berdasarkan ID
    fun getPengurusById(id: Int): Pengurus? {
        val db = readableDatabase

        val cursor = db.query(
            TABLE_PENGURUS,
            null,
            "$COL_ID = ?",
            arrayOf(id.toString()),
            null,
            null,
            null
        )

        cursor.use {
            if (it.moveToFirst()) {
                return Pengurus(
                    id = it.getInt(it.getColumnIndexOrThrow(COL_ID)),
                    nama = it.getString(it.getColumnIndexOrThrow(COL_NAMA)),
                    nim = it.getString(it.getColumnIndexOrThrow(COL_NIM)),
                    angkatan = it.getString(it.getColumnIndexOrThrow(COL_ANGKATAN)),
                    divisi = it.getString(it.getColumnIndexOrThrow(COL_DIVISI)),
                    jabatan = it.getString(it.getColumnIndexOrThrow(COL_JABATAN)),
                    whatsapp = it.getString(it.getColumnIndexOrThrow(COL_WHATSAPP)),
                    email = it.getString(it.getColumnIndexOrThrow(COL_EMAIL)),
                    statusAktif = it.getInt(it.getColumnIndexOrThrow(COL_STATUS))
                )
            }
        }

        return null
    }
}
