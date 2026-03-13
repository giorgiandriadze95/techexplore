package com.hackathon.parentwishy.presentation

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hackathon.parentwishy.R
import com.hackathon.parentwishy.presentation.ParentWishyContract.*
import com.hackathon.ui.component.PrimaryContainer
import com.hackathon.ui.theme.TbcTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParentWishyScreen(
    viewModel: ParentWishyViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    val sheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {
                is ParentWishySideEffect.NavigateBack -> onNavigateBack()
                is ParentWishySideEffect.NavigateToAddTask -> showBottomSheet = true
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        ParentWishyContent(
            state = state,
            onEvent = viewModel::onEvent
        )

        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = sheetState,
                containerColor = TbcTheme.colors.homeBackground,
                dragHandle = { BottomSheetDefaults.DragHandle(color = TbcTheme.colors.loginFieldHint) }
            ) {
                AddTaskSheetContent(
                    onDismiss = { showBottomSheet = false },
                    onSave = { title, desc, reward ->
                        viewModel.onEvent(ParentWishyEvent.OnSaveTask(title, desc, reward))
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ParentWishyContent(
    state: ParentWishyState,
    onEvent: (ParentWishyEvent) -> Unit
) {
    val colors = TbcTheme.colors
    val spacing = TbcTheme.spacing
    val typography = TbcTheme.typography
    val icons = TbcTheme.icons

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.homeBackground)
            .padding(horizontal = spacing.spacing20)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = spacing.spacing24),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { onEvent(ParentWishyEvent.OnBackClick) },
                modifier = Modifier.background(colors.loginFieldHint.copy(alpha = 0.1f), CircleShape)
            ) {
                Icon(painter = painterResource(id = icons.Back), contentDescription = null, tint = colors.loginCardBackground)
            }

            Text(text = stringResource(R.string.wishy), style = typography.title, color = colors.loginCardBackground)

            Row(
                modifier = Modifier
                    .background(colors.loginFieldHint.copy(alpha = 0.1f), CircleShape)
                    .clickable { onEvent(ParentWishyEvent.OnAddTaskClick) }
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(painter = painterResource(id = icons.Add), contentDescription = null, tint = colors.loginCardBackground, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = stringResource(R.string.task), style = typography.subtitle, color = colors.loginCardBackground)
            }
        }

        if (state.children.isNotEmpty()) {
            val pagerState = rememberPagerState(pageCount = { state.children.size })

            LaunchedEffect(pagerState.currentPage) {
                onEvent(ParentWishyEvent.OnChildSelected(state.children[pagerState.currentPage].id))
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                contentPadding = PaddingValues(bottom = spacing.spacing24)
            ) { page ->
                ChildCard(child = state.children[page])
            }
        } else if (state.isLoading) {
            Box(modifier = Modifier.fillMaxWidth().height(160.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = colors.progress)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TaskStatus.entries.forEach { status ->
                val isSelected = state.selectedTab == status
                val taskCount = state.tasks.count { it.status == status }

                val iconRes = when (status) {
                    TaskStatus.PROGRESS -> icons.Progress
                    TaskStatus.REVIEW -> icons.Review
                    TaskStatus.REQUEST -> icons.Requests
                    TaskStatus.DONE -> icons.Done
                }

                val activeColor = when (status) {
                    TaskStatus.PROGRESS -> colors.progress
                    TaskStatus.REVIEW -> colors.review
                    TaskStatus.REQUEST -> colors.request
                    TaskStatus.DONE -> colors.done
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (isSelected) activeColor.copy(alpha = 0.1f) else Color(0xFF1A1F26))
                        .border(if (isSelected) 1.dp else 0.dp, activeColor, RoundedCornerShape(16.dp))
                        .clickable { onEvent(ParentWishyEvent.OnTabSelected(status)) }
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = null,
                        tint = if (isSelected) activeColor else colors.loginFieldHint,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "$taskCount",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Text(
                        text = status.name.lowercase().replaceFirstChar { it.uppercase() },
                        style = typography.subtitle.copy(fontSize = 10.sp),
                        color = if (isSelected) activeColor else colors.loginFieldHint
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(spacing.spacing16))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(spacing.spacing12),
            contentPadding = PaddingValues(bottom = spacing.spacing20)
        ) {
            val filteredTasks = state.tasks.filter { it.status == state.selectedTab }
            items(filteredTasks) { task ->
                TaskItem(task = task)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddTaskSheetContent(
    onDismiss: () -> Unit,
    onSave: (title: String, description: String, reward: Int) -> Unit
) {
    val colors = TbcTheme.colors
    val spacing = TbcTheme.spacing
    val typography = TbcTheme.typography

    var taskTitle by remember { mutableStateOf("") }
    var taskDesc by remember { mutableStateOf("") }
    var taskReward by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(spacing.spacing20)
            .navigationBarsPadding()
    ) {
        Text(
            text = stringResource(R.string.create_new_task),
            style = typography.title,
            color = colors.loginCardBackground
        )
        Spacer(modifier = Modifier.height(spacing.spacing24))

        OutlinedTextField(
            value = taskTitle,
            onValueChange = { taskTitle = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth(),
            shape = TbcTheme.shapes.shape12,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )

        Spacer(modifier = Modifier.height(spacing.spacing16))

        OutlinedTextField(
            value = taskDesc,
            onValueChange = { taskDesc = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth().height(100.dp),
            shape = TbcTheme.shapes.shape12,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )

        Spacer(modifier = Modifier.height(spacing.spacing16))

        OutlinedTextField(
            value = taskReward,
            onValueChange = { if (it.all { c -> c.isDigit() }) taskReward = it },
            label = { Text("Reward Coins") },
            modifier = Modifier.fillMaxWidth(),
            shape = TbcTheme.shapes.shape12,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )

        Spacer(modifier = Modifier.height(spacing.spacing32))

        Button(
            onClick = {
                if (taskTitle.isNotEmpty() && taskReward.isNotEmpty()) {
                    onSave(taskTitle, taskDesc, taskReward.toInt())
                    onDismiss()
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = TbcTheme.shapes.shape12,
            colors = ButtonDefaults.buttonColors(containerColor = colors.homeIconPencil)
        ) {
            Text(
                stringResource(R.string.save_task),
                color = Color.White
            )
        }
    }
}

@Composable
private fun ChildCard(child: ChildUiModel) {
    val colors = TbcTheme.colors
    val typography = TbcTheme.typography
    val spacing = TbcTheme.spacing

    PrimaryContainer {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(48.dp).background(colors.loginFieldHint.copy(alpha = 0.2f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(painter = painterResource(id = TbcTheme.icons.Child), contentDescription = null, tint = colors.loginCardBackground)
                }
                Spacer(modifier = Modifier.width(spacing.spacing12))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = child.name, style = typography.title, color = colors.loginCardBackground)
                    Text(
                        text = stringResource(R.string.tbc_kids),
                        style = typography.subtitle,
                        color = colors.loginFieldHint
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painter = painterResource(id = TbcTheme.icons.Coin), contentDescription = null, tint = Color(0xFFFF9800), modifier = Modifier.size(20.dp))
                    Text(text = " ${child.coins}", style = typography.title, color = colors.coin)
                }
            }

            Spacer(modifier = Modifier.height(spacing.spacing16))
            LinearProgressIndicator(
                progress = { child.progress },
                modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                color = colors.progress,
                trackColor = colors.loginFieldHint.copy(alpha = 0.2f)
            )
            Row(modifier = Modifier.fillMaxWidth().padding(top = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    text = child.taskSummary,
                    style = typography.subtitle,
                    color = colors.loginFieldHint
                )
                Text(
                    text = "${(child.progress * 100).toInt()}%",
                    style = typography.subtitle,
                    color = colors.progress
                )
            }
        }
    }
}

@Composable
private fun TaskItem(task: TaskUiModel) {
    val colors = TbcTheme.colors
    val typography = TbcTheme.typography

    PrimaryContainer {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(40.dp).background(colors.loginFieldHint.copy(alpha = 0.1f), TbcTheme.shapes.shape10),
                contentAlignment = Alignment.Center
            ) {
                Icon(painter = painterResource(id = TbcTheme.icons.Review), contentDescription = null, tint = colors.loginCardBackground)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = task.title, style = typography.subtitle, color = colors.loginCardBackground, fontWeight = FontWeight.Bold)
                Text(text = task.deadline, style = typography.subtitle, color = colors.loginFieldHint)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(painter = painterResource(id = TbcTheme.icons.Coin), contentDescription = null, tint = colors.coin, modifier = Modifier.size(16.dp))
                Text(text = " ${task.reward}", style = typography.subtitle, color = colors.coin, fontWeight = FontWeight.Bold)
            }
        }
    }
}

//@Preview(showSystemUi = true)
//@Composable
//fun ParentWishyPreview() {
//    TbcTheme {
//        ParentWishyContent(
//            state = ParentWishyState(
//                children = listOf(ChildUiModel(1, "Alex", 28)),
//                tasks = listOf(
//                    TaskUiModel(1, "Read a book", "Desc", 15, "Today 6:00 PM", TaskStatus.PROGRESS)
//                )
//            ),
//            onEvent = {}
//        )
//    }
//}