package eu.tutorials.mywishlistapp.data

import kotlinx.coroutines.flow.Flow


/*By using a repository, you can keep your data operations and your business logic separate
  from your UI code. This separation makes your code more modular, easier to test, and flexible in terms of
  changing data sources.

*/
class WishRepository(private val wishDao: WishDao) {

    suspend fun addAWish(wish:Wish){
        wishDao.addAWish(wish)
    }

    fun getWishes(): Flow<List<Wish>> = wishDao.getAllWishes()

    fun getAWishById(id:Long) :Flow<Wish> {
        return wishDao.getAWishById(id)
    }

    suspend fun updateAWish(wish:Wish){
        wishDao.updateAWish(wish)
    }

    suspend fun deleteAWish(wish: Wish){
        wishDao.deleteAWish(wish)
    }
}
