package com.budakattu.sante.di

import android.content.Context
import com.budakattu.sante.data.local.AppDatabase
import androidx.room.Room
import com.budakattu.sante.data.local.dao.FamilyDao
import com.budakattu.sante.data.local.dao.OrderDao
import com.budakattu.sante.data.local.dao.ProductDao
import com.budakattu.sante.data.local.dao.SupplyLogDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Provider
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        val db = Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "budakattu_sante_db"
        )
        .fallbackToDestructiveMigration()
        .build()
        
        return db
    }

    @Provides
    fun provideProductDao(database: AppDatabase): ProductDao = database.productDao()

    @Provides
    fun provideSupplyLogDao(database: AppDatabase): SupplyLogDao = database.supplyLogDao()

    @Provides
    fun provideOrderDao(database: AppDatabase): OrderDao = database.orderDao()

    @Provides
    fun provideFamilyDao(database: AppDatabase): FamilyDao = database.familyDao()

    @Provides
    fun provideCartDao(database: AppDatabase): com.budakattu.sante.data.local.dao.CartDao = database.cartDao()
}
