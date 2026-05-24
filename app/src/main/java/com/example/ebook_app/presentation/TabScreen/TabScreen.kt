package com.example.ebook_app.presentation.TabScreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.ebook_app.presentation.AllBookScreen.AllBookScreen
import com.example.ebook_app.presentation.CategoryScreen.CategoryScreen
import kotlinx.coroutines.launch

@Composable
fun TabScreen(navHostController: NavHostController) {

    val tabs = listOf(
//        TabItemData("Category", Icons.Default.Category),
//        TabItemData("Books", Icons.Default.Book)
        TabItem("Catergory", Icons.Default.Home),
        TabItem("Books", Icons.Default.AccountBox)
    )

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { tabs.size }
    )

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        TabRow(
            selectedTabIndex = pagerState.currentPage
        ) {
            tabs.forEachIndexed { index, tab ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.title,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(tab.title)
                        }
                    }
                )
            }
        }

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            when (page) {
                0 -> CategoryScreen(navHostController)
                1 -> AllBookScreen(navHostController)
            }
        }
    }
}

data class TabItem(
    val title: String,
    val icon: ImageVector
)

//sealed class TabItem(
//    val title: String,
//    val icon: ImageVector
//) {
//    object Category : TabItem("Category", Icons.Default.Category)
//    object Books : TabItem("Books", Icons.Default.Book)
//}