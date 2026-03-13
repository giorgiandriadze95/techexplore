package com.hackathon.parentwishy.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class ChildResponse(
    val id: Int? = null,
    val name: String? = null,
    val totalCoins: Int = 0
)

@Serializable
data class TaskResponse(
    val id: Int? = null,
    val taskId: Int? = null,
    val taskTitle: String? = null,
    val coinReward: Int = 0,
    val childId: Int? = null,
    val childName: String? = null,
    val status: String? = null,
    val isRewardGranted: Boolean = false,
    val createdAt: String? = null
)

@Serializable
data class CreateTaskRequest(
    val parentId: Int,
    val title: String,
    val description: String,
    val type: String,
    val coinReward: Int
)