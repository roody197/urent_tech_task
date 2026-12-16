package urent.tech.task.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import urent.tech.task.data.repo.CitiesRepositoryImpl
import urent.tech.task.domain.CitiesRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    @Singleton
    fun bindCitiesRepository(impl: CitiesRepositoryImpl): CitiesRepository
}
