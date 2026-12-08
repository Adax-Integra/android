package com.example.adaxintegra.data.remote.api

import com.example.adaxintegra.data.remote.dto.ExternalProfileResponseDto
import com.example.adaxintegra.data.remote.dto.ExternalUserListResponseDto
import com.example.adaxintegra.data.remote.dto.ReviewVerificationRequestDto
import com.example.adaxintegra.data.remote.dto.UpdateExternalProfileRequestDto
import com.example.adaxintegra.data.remote.dto.VerificationReviewResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.Path
import retrofit2.http.Query

interface ExternalUserApi {
    // G-16: admin consults the list of external accounts (requires the admin token).
    // A null search is not sent, so the backend does not filter by text
    @GET("api/internal-users/external-users")
    suspend fun getExternalUsers(
        @Header("Authorization") authorization: String,
        @Query("page") page: Int,
        @Query("search") search: String?,
        @Query("status") status: String,
        @Query("sort") sort: String,
    ): ExternalUserListResponseDto

    // G-07: retrieve an external user's profile
    @GET("api/internal-users/external-users/{userId}")
    suspend fun getExternalProfile(
        @Header("Authorization") authorization: String,
        @Path("userId") userId: String,
    ): ExternalProfileResponseDto

    // G-07: update editable fields with administrator authorization
    @PATCH("api/internal-users/external-users/{userId}")
    suspend fun updateExternalProfile(
        @Header("Authorization") authorization: String,
        @Path("userId") userId: String,
        @Body request: UpdateExternalProfileRequestDto,
    ): ExternalProfileResponseDto

    // Deletes an external account and all of her data (admin or internal token)
    @DELETE("api/internal-users/external-users/{userId}")
    suspend fun deleteExternalUser(
        @Header("Authorization") authorization: String,
        @Path("userId") userId: String,
    ): Response<Unit>

    // B-02: approve (VERIFICADO) or reject (NO_VERIFICADO) an account under review
    @PATCH("api/internal-users/external-users/{userId}/verification")
    suspend fun reviewVerification(
        @Header("Authorization") authorization: String,
        @Path("userId") userId: String,
        @Body request: ReviewVerificationRequestDto,
    ): VerificationReviewResponseDto
}
