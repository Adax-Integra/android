package com.example.adaxintegra.di

import com.example.adaxintegra.data.remote.api.ActivityLogApi
import com.example.adaxintegra.data.remote.api.AuthApi
import com.example.adaxintegra.data.remote.api.CaseApi
import com.example.adaxintegra.data.remote.api.CollaboratorApi
import com.example.adaxintegra.data.remote.api.EventApi
import com.example.adaxintegra.data.remote.api.ExpedientApi
import com.example.adaxintegra.data.remote.api.HelpApi
import com.example.adaxintegra.data.remote.api.PrivacyPolicyApi
import com.example.adaxintegra.data.remote.api.ProfileApi
import com.example.adaxintegra.data.remote.api.RecordApi
import com.example.adaxintegra.data.remote.api.ReportApi
import com.example.adaxintegra.data.remote.api.ViolenceApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

// Network module is the network manager for the app,
// it makes communications whenever someone needs an internet communication
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val BASE_URL = "https://dev-api.adaxdigitales.com"

    // Server testing: use "https://dev-api.adaxdigitales.com", enable networkSecurityConfig
    // Local testing: use "http://localhost:3001/", enable networkSecurityConfig
    // in AndroidManifest and run "adb reverse tcp:3001 tcp:3001".
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            // Avoids logging credentials, tokens and case information
            level = HttpLoggingInterceptor.Level.NONE
        }
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    @Singleton
    fun provideCaseApi(retrofit: Retrofit): CaseApi = retrofit.create(CaseApi::class.java)

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi = retrofit.create(AuthApi::class.java)

    @Provides
    @Singleton
    fun provideCollaboratorApi(retrofit: Retrofit): CollaboratorApi =
        retrofit.create(CollaboratorApi::class.java)

    @Provides
    @Singleton
    fun provideProfileApi(retrofit: Retrofit): ProfileApi = retrofit.create(ProfileApi::class.java)

    @Provides
    @Singleton
    fun provideExpedientApi(retrofit: Retrofit): ExpedientApi =
        retrofit.create(ExpedientApi::class.java)

    @Provides
    @Singleton
    fun provideActivityLogApi(retrofit: Retrofit): ActivityLogApi =
        retrofit.create(ActivityLogApi::class.java)

    @Provides
    @Singleton
    fun provideRecordApi(retrofit: Retrofit): RecordApi = retrofit.create(RecordApi::class.java)

    @Provides
    @Singleton
    fun providePrivacyPolicyApi(retrofit: Retrofit): PrivacyPolicyApi =
        retrofit.create(PrivacyPolicyApi::class.java)

    @Provides
    @Singleton
    fun provideReportApi(retrofit: Retrofit): ReportApi = retrofit.create(ReportApi::class.java)

    @Provides
    @Singleton
    fun provideHelpApi(retrofit: Retrofit): HelpApi = retrofit.create(HelpApi::class.java)

    @Provides
    @Singleton
    fun provideEventApi(retrofit: Retrofit): EventApi = retrofit.create(EventApi::class.java)

    @Provides
    @Singleton
    fun provideViolenceApi(retrofit: Retrofit): ViolenceApi =
        retrofit.create(ViolenceApi::class.java)
}
