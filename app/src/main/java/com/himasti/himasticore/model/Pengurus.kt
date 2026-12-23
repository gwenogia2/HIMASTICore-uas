
package com.himasti.himasticore.model

data class Pengurus(
    val id: Int = 0,
    val nama: String,
    val nim: String,
    val angkatan: String,
    val divisi: String,
    val jabatan: String,
    val whatsapp: String,
    val email: String,
    val statusAktif: Int = 1
)
