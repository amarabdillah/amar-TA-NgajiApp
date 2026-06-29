package id.amar.ngajiaapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import id.amar.ngajiaapp.data.model.Hafalan
import id.amar.ngajiaapp.data.model.HurufHijaiyah
import id.amar.ngajiaapp.data.model.MateriIqra
import id.amar.ngajiaapp.data.model.MateriTajwid
import id.amar.ngajiaapp.data.model.RiwayatLatihan

@Database(
    entities = [
        HurufHijaiyah::class,
        MateriIqra::class,
        MateriTajwid::class,
        Hafalan::class,
        RiwayatLatihan::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ngajivoice_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
