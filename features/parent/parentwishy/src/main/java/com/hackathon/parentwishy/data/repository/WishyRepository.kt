package com.hackathon.parentwishy.data.repository

import com.hackathon.parentwishy.data.remote.WishyApi
import com.hackathon.parentwishy.data.remote.model.*
import retrofit2.Response
import javax.inject.Inject

class WishyRepository @Inject constructor(
    private val wishyApi: WishyApi
) {
    suspend fun getChildren(parentId: Int): Response<List<ChildResponse>> {
        return wishyApi.getChildren(parentId)
    }

    suspend fun getTasksByChild(childId: Int): Response<List<TaskResponse>> {
        return wishyApi.getTasksByChild(childId)
    }

    suspend fun createTask(request: CreateTaskRequest): Response<Unit> {
        return wishyApi.createTask(request)
    }

    suspend fun getBalance(childId: Int): Response<BalanceResponse> {
        return wishyApi.getBalance(childId)
    }
}