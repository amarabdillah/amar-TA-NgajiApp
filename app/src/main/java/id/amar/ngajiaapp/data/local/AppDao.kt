package id.amar.ngajiaapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import id.amar.ngajiaapp.data.model.Hafalan
import id.amar.ngajiaapp.data.model.HurufHijaiyah
import id.amar.ngajiaapp.data.model.MateriIqra
import id.amar.ngajiaapp.data.model.MateriTajwid
import id.amar.ngajiaapp.data.model.RiwayatLatihan
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM huruf_hijaiyah")
    fun getAllHuruf(): Flow<List<HurufHijaiyah>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHuruf(huruf: List<HurufHijaiyah>)

    @Query("SELECT * FROM materi_iqra WHERE jilid = :jilid")
    fun getMateriIqraByJilid(jilid: Int): Flow<List<MateriIqra>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMateriIqra(materi: List<MateriIqra>)

    @Query("SELECT * FROM materi_tajwid")
    fun getAllTajwid(): Flow<List<MateriTajwid>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTajwid(tajwid: List<MateriTajwid>)

    @Query("SELECT * FROM hafalan")
    fun getAllHafalan(): Flow<List<Hafalan>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHafalan(hafalan: Hafalan)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHafalanList(hafalan: List<Hafalan>)

    @Query("SELECT * FROM riwayat_latihan ORDER BY tanggal DESC")
    fun getRiwayatLatihan(): Flow<List<RiwayatLatihan>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRiwayatLatihan(riwayat: RiwayatLatihan)
}
