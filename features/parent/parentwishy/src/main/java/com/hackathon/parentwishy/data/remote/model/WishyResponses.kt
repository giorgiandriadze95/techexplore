package com.hackathon.parentwishy.data.remote.model

import kotlinx.serialization.SerialName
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
    @SerialName("taskTitle") val taskTitle: String? = null,
    @SerialName("coinReward") val coinReward: Int = 0,
    val childId: Int? = null,
    val status: String? = null,
    val createdAt: String? = null,
    val description: String? = null
)

@Serializable
data class CreateTaskRequest(
    val parentId: Int,
    val title: String,
    val description: String,
    val type: String,
    val coinReward: Int
)

@Serializable
data class BalanceResponse(
    val coinBalance: Int,
    val moneyBalance: Double
)