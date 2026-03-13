package com.hackathon.parentwishy.presentation

import androidx.lifecycle.viewModelScope
import com.hackathon.common.base.BaseViewModel
import com.hackathon.parentwishy.data.remote.model.CreateTaskRequest
import com.hackathon.parentwishy.data.repository.WishyRepository
import com.hackathon.parentwishy.presentation.ParentWishyContract.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ParentWishyViewModel @Inject constructor(
    private val repository: WishyRepository
) : BaseViewModel<ParentWishyState, ParentWishyEvent, ParentWishySideEffect>(ParentWishyState()) {

    init {
        val initialChildren = listOf(
            ChildUiModel(id = 2, name = "Alice", coins = 0, progress = 0f, taskSummary = "0 tasks"),
            ChildUiModel(id = 3, name = "Bob", coins = 0, progress = 0f, taskSummary = "0 tasks"),
            ChildUiModel(id = 4, name = "Charlie", coins = 0, progress = 0f, taskSummary = "0 tasks")
        )

        updateState { it.copy(
            children = initialChildren,
            selectedChildId = 2
        )}

        initialChildren.forEach { child ->
            loadChildData(child.id)
        }

        loadTasks(2)
    }

    override fun onEvent(event: ParentWishyEvent) {
        when (event) {
            is ParentWishyEvent.OnBackClick -> emitSideEffect(ParentWishySideEffect.NavigateBack)
            is ParentWishyEvent.OnAddTaskClick -> emitSideEffect(ParentWishySideEffect.NavigateToAddTask)
            is ParentWishyEvent.OnChildSelected -> {
                updateState { it.copy(selectedChildId = event.childId) }
                loadTasks(event.childId)
            }
            is ParentWishyEvent.OnTabSelected -> updateState { it.copy(selectedTab = event.status) }
            is ParentWishyEvent.OnSaveTask -> onSaveTask(event.title, event.description, event.reward)
        }
    }

    private fun loadChildData(childId: Int) {
        viewModelScope.launch {
            val balanceResponse = repository.getBalance(childId)
            val tasksResponse = repository.getTasksByChild(childId)

            if (balanceResponse.isSuccessful && tasksResponse.isSuccessful) {
                val balance = balanceResponse.body()
                val tasks = tasksResponse.body() ?: emptyList()

                val totalTasks = tasks.size
                val doneTasks = tasks.count { it.status == "Approved" }
                val progressValue = if (totalTasks > 0) doneTasks.toFloat() / totalTasks else 0f

                updateState { currentState ->
                    currentState.copy(
                        children = currentState.children.map { child ->
                            if (child.id == childId) {
                                child.copy(
                                    coins = balance?.coinBalance ?: 0,
                                    progress = progressValue,
                                    taskSummary = "$doneTasks/$totalTasks tasks"
                                )
                            } else child
                        }
                    )
                }
            }
        }
    }

    private fun loadTasks(childId: Int) {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            val response = repository.getTasksByChild(childId)
            if (response.isSuccessful) {
                val rawTasks = response.body() ?: emptyList()
                val tasks = rawTasks.map { dto ->
                    TaskUiModel(
                        id = dto.id ?: 0,
                        title = dto.taskTitle ?: "No Title",
                        description = dto.description ?: "",
                        reward = dto.coinReward,
                        deadline = dto.createdAt?.substringBefore("T") ?: "",
                        status = when (dto.status) {
                            "CompletedByChild" -> TaskStatus.REVIEW
                            "Approved" -> TaskStatus.DONE
                            "Accepted", "Assigned" -> TaskStatus.PROGRESS
                            else -> TaskStatus.REQUEST
                        }
                    )
                }
                updateState { it.copy(isLoading = false, tasks = tasks) }
            } else {
                updateState { it.copy(isLoading = false) }
            }
        }
    }

    private fun onSaveTask(title: String, desc: String, reward: Int) {
        viewModelScope.launch {
            val request = CreateTaskRequest(
                parentId = 1,
                title = title,
                description = desc,
                type = "Household",
                coinReward = reward
            )
            val response = repository.createTask(request)
            if (response.isSuccessful) {
                state.value.selectedChildId?.let {
                    loadChildData(it)
                    loadTasks(it)
                }
            }
        }
    }
}