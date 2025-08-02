package com.example.gallery.presentation.components

import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.gallery.domein.Tabs
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun TopBar(pagerState: PagerState, coroutineScope: CoroutineScope, modifier: Modifier = Modifier) {
    TabRow(
        selectedTabIndex = pagerState.currentPage,
        modifier = modifier
    ) {
        Tabs.entries.forEachIndexed { index, tab ->
            Tab(
                selected = pagerState.currentPage == index,
                onClick = {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(index)
                    }
                },
                text = { Text(tab.option, color = Color.White) }
            )
        }
    }
}