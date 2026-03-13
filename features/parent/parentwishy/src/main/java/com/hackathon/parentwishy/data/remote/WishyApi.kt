package com.hackathon.parentwishy.data.remote

import com.hackathon.parentwishy.data.remote.model.ChildResponse
import com.hackathon.parentwishy.data.remote.model.CreateTaskRequest
import com.hackathon.parentwishy.data.remote.model.TaskResponse
import retrofit2.Response
import retrofit2.http.*

interface WishyApi {
    @GET("tasks/parent/{parentId}")
    suspend fun getChildren(@Path("parentId") parentId: Int): Response<List<ChildResponse>>

    @GET("tasks/child/{childId}")
    suspend fun getTasksByChild(@Path("childId") childId: Int): Response<List<TaskResponse>>

    @POST("tasks")
    suspend fun createTask(@Body request: CreateTaskRequest): Response<Unit>
}