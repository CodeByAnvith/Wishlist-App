package eu.tutorials.mywishlistapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

// dao class is class which contains CRUD operations
@Dao
abstract class WishDao { // abstract class is a class which have methods that are not implemented

    // insert is used to insert something in the database
    @Insert(onConflict = OnConflictStrategy.IGNORE) // onConflict is used to prevent duplication, OnConflictStrategy.IGNORE ignores the duplicate
    abstract suspend fun addAWish(wishEntity: Wish)

    // Loads all wishes from the wish table
    @Query("Select * from `wish-table`")
    abstract fun getAllWishes(): Flow<List<Wish>> // did not use suspend here cause i am using flow

    @Update
    abstract suspend fun updateAWish(wishEntity: Wish)

    @Delete
    abstract suspend fun deleteAWish(wishEntity: Wish)

    @Query("Select * from `wish-table` where id=:id")
    abstract fun getAWishById(id:Long): Flow<Wish> // did not use suspend here cause i am using flow

}
