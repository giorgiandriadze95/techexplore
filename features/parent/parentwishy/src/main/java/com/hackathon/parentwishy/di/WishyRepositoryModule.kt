package com.hackathon.parentwishy.di

import com.hackathon.parentwishy.data.remote.WishyApi
import com.hackathon.parentwishy.data.repository.WishyRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object WishyRepositoryModule {

    @Provides
    @Singleton
    fun provideWishyApi(retrofit: Retrofit): WishyApi {
        return retrofit.create(WishyApi::class.java)
    }

    @Provides
    @Singleton
    fun provideWishyRepository(wishyApi: WishyApi): WishyRepository {
        return WishyRepository(wishyApi)
    }
}