package com.example.spotlightcompose.di

import com.example.spotlightcompose.data.datasource.RemoteDataSource
import com.example.spotlightcompose.data.datasource.RemoteDataSourceImpl
import com.example.spotlightcompose.data.repository.ScreenItemRepositoryImpl
import com.example.spotlightcompose.domain.repository.ScreenItemRepository
import com.example.spotlightcompose.domain.usecase.ScreenItemDataUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltModule {

    @Binds
    abstract fun provideScreenItemSource(remoteScreenItemImpl: RemoteDataSourceImpl): RemoteDataSource

    @Binds
    abstract fun provideScreenItemRepository(screenItemRepositoryImpl: ScreenItemRepositoryImpl): ScreenItemRepository

}

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    fun provideScreenItemDataUseCase(repository: ScreenItemRepository): ScreenItemDataUseCase {
        return ScreenItemDataUseCase(repository)
    }
}
