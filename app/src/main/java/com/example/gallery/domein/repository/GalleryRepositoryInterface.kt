package com.example.gallery.domein.repository

import com.example.gallery.data.repository.GalleryRepository
import com.example.gallery.domein.MediaItem
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object GalleryRepositoryModule {

    @Provides
    fun provideRepositoryClient(): GalleryRepository = GalleryRepository()
}