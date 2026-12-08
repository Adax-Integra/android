package com.example.adaxintegra.domain.usecases

import com.example.adaxintegra.domain.common.Result
import com.example.adaxintegra.domain.repository.ExternalUserRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

// The admin or the internal staff deletes an external account
class DeleteExternalUserUseCase @Inject constructor(
    private val repository: ExternalUserRepository,
) {
    operator fun invoke(userId: String): Flow<Result<Unit>> = flow {
        emit(Result.Loading)

        try {
            repository.deleteExternalUser(userId)
            emit(Result.Success(Unit))
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            emit(Result.Error(exception))
        }
    }
}
