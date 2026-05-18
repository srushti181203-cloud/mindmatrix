package com.budakattu.sante.di

import com.budakattu.sante.data.repository.FamilyRepositoryImpl
import com.budakattu.sante.data.repository.OrderRepositoryImpl
import com.budakattu.sante.data.repository.ProductRepositoryImpl
import com.budakattu.sante.data.repository.SupplyLogRepositoryImpl
import com.budakattu.sante.domain.repository.FamilyRepository
import com.budakattu.sante.domain.repository.OrderRepository
import com.budakattu.sante.domain.repository.ProductRepository
import com.budakattu.sante.domain.repository.SupplyLogRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        productRepositoryImpl: ProductRepositoryImpl
    ): ProductRepository

    @Binds
    @Singleton
    abstract fun bindOrderRepository(
        orderRepositoryImpl: OrderRepositoryImpl
    ): OrderRepository

    @Binds
    @Singleton
    abstract fun bindSupplyLogRepository(
        supplyLogRepositoryImpl: SupplyLogRepositoryImpl
    ): SupplyLogRepository

    @Binds
    @Singleton
    abstract fun bindFamilyRepository(
        familyRepositoryImpl: FamilyRepositoryImpl
    ): FamilyRepository
}
