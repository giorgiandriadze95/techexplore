package com.hackathon.parentwishy.presentation

interface ParentWishyContract {
    data class ParentWishyState(
        val isLoading: Boolean = false,
        val children: List<ChildUiModel> = emptyList(),
        val selectedChildId: Int? = null,
        val tasks: List<TaskUiModel> = emptyList(),
        val selectedTab: TaskStatus = TaskStatus.PROGRESS
    )

    sealed interface ParentWishyEvent {
        object OnBackClick : ParentWishyEvent
        object OnAddTaskClick : ParentWishyEvent
        data class OnChildSelected(val childId: Int) : ParentWishyEvent
        data class OnTabSelected(val status: TaskStatus) : ParentWishyEvent
        data class OnSaveTask(val title: String, val description: String, val reward: Int) : ParentWishyEvent
    }

    sealed interface ParentWishySideEffect {
        object NavigateBack : ParentWishySideEffect
        object NavigateToAddTask : ParentWishySideEffect
    }
}

data class ChildUiModel(
    val id: Int,
    val name: String,
    val coins: Int,
    val progress: Float,
    val taskSummary: String
)

data class TaskUiModel(
    val id: Int,
    val title: String,
    val description: String,
    val reward: Int,
    val deadline: String,
    val status: TaskStatus
)

enum class TaskStatus {
    PROGRESS, REVIEW, REQUEST, DONE
}