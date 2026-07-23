package com.yogi.myapplication.di

import com.yogi.myapplication.data.remote.ApiService
import com.yogi.myapplication.data.repository.PanRepositoryImpl
import com.yogi.myapplication.domain.repository.PanRepository
import com.yogi.myapplication.domain.usecase.VerifyPanUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {

        return Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
    }

    @Provides
    @Singleton
    fun provideApi(
        retrofit: Retrofit
    ): ApiService {

        return retrofit.create(
            ApiService::class.java
        )
    }

    @Provides
    @Singleton
    fun provideRepository(
        apiService: ApiService
    ): PanRepository {

        return PanRepositoryImpl(apiService)
    }

    @Provides
    @Singleton
    fun provideUseCase(
        repository: PanRepository
    ): VerifyPanUseCase {

        return VerifyPanUseCase(repository)
    }
}