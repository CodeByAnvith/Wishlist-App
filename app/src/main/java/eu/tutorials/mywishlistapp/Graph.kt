package eu.tutorials.mywishlistapp

import android.content.Context
import androidx.room.Room
import eu.tutorials.mywishlistapp.data.WishDatabase
import eu.tutorials.mywishlistapp.data.WishRepository

//instantiating the database
// object is a keyword used to declare a singleton
//singleton is a class of which only one instance will exist in the application
// it provided dependencies to the rest of the app
object Graph {
    lateinit var database: WishDatabase

    val wishRepository by lazy{ // what lazy does is that wishRepository is only loaded when it is required
        WishRepository(wishDao = database.wishDao())
    }

    fun provide(context: Context){
        database = Room.databaseBuilder(context, WishDatabase::class.java, "wishlist.db").build()
    }
}
