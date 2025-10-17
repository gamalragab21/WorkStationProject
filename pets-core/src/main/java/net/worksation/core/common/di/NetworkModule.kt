package net.worksation.core.common.di


import com.google.gson.Gson
import com.google.gson.GsonBuilder
import net.worksation.core.BuildConfig
import net.worksation.core.common.data.repository.remote.ApiService
import net.worksation.core.common.data.repository.remote.HeaderInterceptor
import net.worksation.core.common.data.repository.remote.RetrofitNetworkProvider
import net.worksation.core.common.domain.repository.remote.INetworkProvider
import okhttp3.Cache
import okhttp3.ConnectionPool
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.File
import java.util.UUID
import java.util.concurrent.TimeUnit

internal val networkModule = module {
    single<Gson> {
        GsonBuilder().create()
    }

    single<ApiService> {
        get<Retrofit>().create(ApiService::class.java)
    }

    single<INetworkProvider> {
        RetrofitNetworkProvider(get())
    }

    single<Interceptor> {
        HeaderInterceptor()
    }

    single<OkHttpClient.Builder> {
        OkHttpClient().newBuilder().apply {
            cache(get())
            connectTimeout(30L, TimeUnit.SECONDS)
            retryOnConnectionFailure(true)
            connectionPool(
                ConnectionPool(30L.toInt(), 500000, TimeUnit.MILLISECONDS)
            )
            readTimeout(30L, TimeUnit.SECONDS)
            writeTimeout(30L, TimeUnit.SECONDS)
            addInterceptor(get<Interceptor>())
            addInterceptor(
                getHttpLoggingInterceptor()
            )
        }
    }

    single<Cache> {
        Cache(File(System.getProperty("java.io.tmpdir"), UUID.randomUUID().toString()), 1024)
    }

    single<Retrofit> {
        Retrofit.Builder().client(get<OkHttpClient.Builder>().build()).baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create(get()))
            .build()
    }
}

private fun getHttpLoggingInterceptor() = HttpLoggingInterceptor().apply {
    level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
    else HttpLoggingInterceptor.Level.NONE
}