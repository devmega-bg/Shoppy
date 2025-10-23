package com.mendhie.shoppy.data.di

import com.mendhie.shoppy.data.repoimpl.CartRepoImpl
import com.mendhie.shoppy.data.repoimpl.StoreRepoImpl
import com.mendhie.shoppy.domain.repositories.CartRepository
import com.mendhie.shoppy.domain.repositories.StoreRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Binds repository implementations to their interfaces for dependency injection.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepoModule {

    @Binds
    @Singleton
    abstract fun bindCartRepository(
        impl: CartRepoImpl
    ): CartRepository

    @Binds
    @Singleton
    abstract fun bindStoreRepository(
        impl: StoreRepoImpl
    ): StoreRepository
}