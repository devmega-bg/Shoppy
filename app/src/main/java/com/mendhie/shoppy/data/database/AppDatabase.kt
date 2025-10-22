package com.mendhie.shoppy.data.database

import android.util.Log
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.mendhie.shoppy.domain.models.Cart
import com.mendhie.shoppy.domain.models.Category
import com.mendhie.shoppy.domain.models.Product
import com.mendhie.shoppy.domain.models.User
import javax.inject.Inject

@Database(
    entities = [User::class, Product::class, Cart::class, Category::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase: RoomDatabase() {
    abstract fun storeDoa(): ShoppyDao

    class DbCallback @Inject constructor(): RoomDatabase.Callback(){
        private val TAG = "AppDatabase"
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            Log.i(TAG, "onCreate: db created")
        }
    }
}