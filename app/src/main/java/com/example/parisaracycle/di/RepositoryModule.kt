package com.example.parisaracycle.di

import com.example.parisaracycle.data.repository.DangerRepositoryImpl
import com.example.parisaracycle.data.repository.EcoRepositoryImpl
import com.example.parisaracycle.domain.repository.DangerRepository
import com.example.parisaracycle.domain.repository.EcoRepository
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
    abstract fun bindDangerRepository(
        dangerRepositoryImpl: DangerRepositoryImpl
    ): DangerRepository

    @Binds
    @Singleton
    abstract fun bindEcoRepository(
        ecoRepositoryImpl: EcoRepositoryImpl
    ): EcoRepository
}
