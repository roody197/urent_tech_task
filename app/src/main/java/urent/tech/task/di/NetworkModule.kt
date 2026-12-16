package urent.tech.task.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import kotlinx.serialization.json.Json
import urent.tech.task.data.network.factory.HttpClientFactory
import urent.tech.task.data.network.factory.NetworkJson
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideJson(): Json = NetworkJson

    @Provides
    @Singleton
    fun provideHttpClient(json: Json): HttpClient = HttpClientFactory.create()
}
