package id.amar.ngajiaapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "huruf_hijaiyah")
data class HurufHijaiyah(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nama_huruf: String,
    val audio: String, // Bisa path file lokal atau identifier audio
    val deskripsi: String
)

@Entity(tableName = "materi_iqra")
data class MateriIqra(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val jilid: Int,
    val judul: String,
    val audio: String
)

@Entity(tableName = "materi_tajwid")
data class MateriTajwid(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val judul: String,
    val materi: String,
    val audio: String
)

@Entity(tableName = "hafalan")
data class Hafalan(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nama_surah: String,
    val status: String, // misal: "Belum", "Selesai"
    val nilai: Int
)

@Entity(tableName = "riwayat_latihan")
data class RiwayatLatihan(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val materi: String,
    val tanggal: Long, // timestamp
    val nilai: Int
)
