package eu.tutorials.mywishlistapp

import android.app.Application

// application class is instantiated before any other class when we create our app
// go to android manifest xml file and android:name=".WishListApp" in application
class WishListApp:Application() {
    override fun onCreate() {
        super.onCreate()
        Graph.provide(this)
    }
}
