package com.app.tiktokcompose.di

import com.app.tiktokcompose.data.api.MovieApiService
import com.app.tiktokcompose.feature.daggervisualizer.graph.DaggerGraphTracker
import dagger.Module
import dagger.Provides
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
class NetworkModule {

    @Provides
    @Singleton
    @BaseUrl
    fun provideBaseUrl(): String = "https://api.poiskkino.dev/"

    @Provides
    @Singleton
    @ApiKey
    fun provideApiKey(): String = "NKV70XT-CPS4C16-HRTA6JW-ET0EVFT"

    @Provides
    @Singleton
    fun provideOkHttpClient(
        @ApiKey apiKey: String
    ): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        val headerInterceptor = Interceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("X-API-KEY", apiKey)
                .addHeader("Accept", "application/json")
                .build()
            chain.proceed(request)
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(headerInterceptor)
            .addInterceptor(loggingInterceptor)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()

        DaggerGraphTracker.log(
            title = "@Provides OkHttpClient",
            detail = "Created OkHttpClient instance @0x${Integer.toHexString(client.hashCode())} with X-API-KEY interceptor.",
            codeSnippet = """
                @Provides
                @Singleton
                fun provideOkHttpClient(@ApiKey apiKey: String): OkHttpClient {
                    return OkHttpClient.Builder()
                        .addInterceptor { chain ->
                            chain.proceed(chain.request().newBuilder()
                                .addHeader("X-API-KEY", apiKey).build())
                        }.build()
                }
            """.trimIndent()
        )

        return client
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        @BaseUrl baseUrl: String,
        okHttpClient: OkHttpClient
    ): Retrofit {
        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        DaggerGraphTracker.log(
            title = "@Provides Retrofit",
            detail = "Created Retrofit instance @0x${Integer.toHexString(retrofit.hashCode())} using BaseUrl: $baseUrl",
            codeSnippet = """
                @Provides
                @Singleton
                fun provideRetrofit(@BaseUrl baseUrl: String, client: OkHttpClient): Retrofit {
                    return Retrofit.Builder()
                        .baseUrl(baseUrl)
                        .client(client)
                        .addConverterFactory(GsonConverterFactory.create())
                        .build()
                }
            """.trimIndent()
        )

        return retrofit
    }

    @Provides
    @Singleton
    fun provideMovieApiService(retrofit: Retrofit): MovieApiService {
        val apiService = retrofit.create(MovieApiService::class.java)

        DaggerGraphTracker.log(
            title = "@Provides MovieApiService",
            detail = "Created proxy implementation for MovieApiService interface.",
            codeSnippet = """
                @Provides
                @Singleton
                fun provideMovieApiService(retrofit: Retrofit): MovieApiService {
                    return retrofit.create(MovieApiService::class.java)
                }
            """.trimIndent()
        )

        return apiService
    }
}
