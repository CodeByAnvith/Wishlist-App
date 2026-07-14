package eu.tutorials.mywishlistapp.data

import androidx.room.Database
import androidx.room.RoomDatabase

//wish database shows how the database should like
@Database(
    entities = [Wish::class], //[] is an array
    version = 1, // 1st version cause this is first database
    exportSchema = false
)
abstract class WishDatabase : RoomDatabase() {
    abstract fun wishDao(): WishDao
}
