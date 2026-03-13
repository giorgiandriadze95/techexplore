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
        loadChildren(parentId = 1)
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

    private fun loadChildren(parentId: Int) {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            val response = repository.getChildren(parentId)
            if (response.isSuccessful) {
                val list = response.body()?.map {
                    ChildUiModel(
                        id = it.id ?: 0,
                        name = it.name ?: "Child",
                        coins = it.totalCoins,
                        progress = 0f,
                        taskSummary = "0/0 tasks"
                    )
                } ?: emptyList()
                updateState { it.copy(isLoading = false, children = list, selectedChildId = list.firstOrNull()?.id) }
                list.firstOrNull()?.let { loadTasks(it.id) }
            } else {
                updateState { it.copy(isLoading = false) }
            }
        }
    }

    private fun loadTasks(childId: Int) {
        viewModelScope.launch {
            val response = repository.getTasksByChild(childId)
            if (response.isSuccessful) {
                val rawTasks = response.body() ?: emptyList()

                val tasks = rawTasks.map { dto ->
                    TaskUiModel(
                        id = dto.id ?: 0,
                        title = dto.taskTitle ?: "No Title",
                        description = "",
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

                val doneTasks = tasks.count { it.status == TaskStatus.DONE }
                val totalTasks = tasks.size
                val progressValue = if (totalTasks > 0) doneTasks.toFloat() / totalTasks else 0f

                updateState { currentState ->
                    currentState.copy(
                        tasks = tasks,
                        children = currentState.children.map { child ->
                            if (child.id == childId) {
                                child.copy(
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

    private fun onSaveTask(title: String, desc: String, reward: Int) {
        viewModelScope.launch {
            val request = CreateTaskRequest(
                parentId = 1,
                title = title,
                description = desc,
                type = "Household",
                coinReward = reward
            )
            if (repository.createTask(request).isSuccessful) {
                state.value.selectedChildId?.let { loadTasks(it) }
            }
        }
    }
}