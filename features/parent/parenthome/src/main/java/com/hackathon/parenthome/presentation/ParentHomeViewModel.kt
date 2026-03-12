package com.hackathon.parenthome.presentation

import com.hackathon.common.base.BaseViewModel
import com.hackathon.parenthome.presentation.ParentHomeContract.ParentHomeEvent
import com.hackathon.parenthome.presentation.ParentHomeContract.ParentHomeSideEffect
import com.hackathon.parenthome.presentation.ParentHomeContract.ParentHomeState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ParentHomeViewModel @Inject constructor() :
    BaseViewModel<ParentHomeState, ParentHomeEvent, ParentHomeSideEffect>(ParentHomeState()) {

    override fun onEvent(event: ParentHomeEvent) {
        when (event) {
            ParentHomeEvent.OnWishyClick -> {
                emitSideEffect(ParentHomeSideEffect.NavigateToWishyDetails)
            }
        }
    }
}