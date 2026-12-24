// di/RepositoryModule.kt
package com.Tixi.shopapp.di

import com.Tixi.shopapp.data.repository.AuthRepositoryImpl
import com.Tixi.shopapp.data.repository.CategoryRepositoryImpl
import com.Tixi.shopapp.data.repository.OrderRepositoryImpl
import com.Tixi.shopapp.data.repository.ProductRepositoryImpl
import com.Tixi.shopapp.data.repository.UserRepositoryImpl
import com.Tixi.shopapp.domain.repository.AuthRepository
import com.Tixi.shopapp.domain.repository.CategoryRepository
import com.Tixi.shopapp.domain.repository.OrderRepository
import com.Tixi.shopapp.domain.repository.ProductRepository
import com.Tixi.shopapp.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds @Singleton
    abstract fun bindCategoryRepository(
        impl: CategoryRepositoryImpl,
    ): CategoryRepository

    @Binds @Singleton
    abstract fun bindProductRepository(impl: ProductRepositoryImpl): ProductRepository

    @Binds @Singleton
    abstract fun bindOrderRepository(impl: OrderRepositoryImpl): OrderRepository

    @Binds @Singleton
    abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository
}
