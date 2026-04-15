package com.example.simpleapp.feature.auth.data

import com.example.simpleapp.feature.auth.domain.AuthRepository

class FakeAuthRepository : AuthRepository {
    override suspend fun signIn(email: String, password: String): Result<Unit> {
        return Result.success(Unit)
    }

    override suspend fun signUp(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ): Result<Unit> {
        return Result.success(Unit)
    }
}
