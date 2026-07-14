package eu.tutorials.mywishlistapp.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

//entity class is used for dao class
@Entity(tableName="wish-table")
data class Wish(
    @PrimaryKey(autoGenerate = true)// primary key is a unique identifier for the rows in the table ,autogenerate automatically increments the id by 1 and make the id a primary key
    val id: Long = 0L,
    @ColumnInfo(name="wish-title")
    val title: String="",
    @ColumnInfo(name="wish-desc")
    val description:String=""
)

