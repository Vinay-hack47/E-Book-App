package com.example.ebook_app.presentation.HomeScreen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import androidx.navigation.NavHostController
import com.example.ebook_app.R
import com.example.ebook_app.presentation.TabScreen.TabScreen
import kotlinx.coroutines.launch

// ✅ Drawer Item Model
data class DrawerItem(
    val title: String,
    val icon: @Composable (() -> Unit)? = null,
    val action: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navHostController: NavHostController) {

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current

    val scrollBehavior =
        TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    // ✅ Drawer Items List
    val drawerItems = listOf(
        DrawerItem(
            title = "Home",
            icon = {
                Icon(Icons.Default.Menu, contentDescription = null)
            }
        ) {
            navHostController.navigate("home") {
                popUpTo("home") { inclusive = true }
            }
        },

        DrawerItem(
            title = "Version 1.0",
            icon = {
                Icon(Icons.Default.Info, contentDescription = null)
            }
        ) {
            Toast.makeText(context, "Version 1.0", Toast.LENGTH_SHORT).show()
        },

        DrawerItem(
            title = "Contact Me",
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.github),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }
        ) {
            uriHandler.openUri("https://github.com/Vinay-hack47")
        },

        DrawerItem(
            title = "Source Code",
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.github),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }
        ) {
            uriHandler.openUri("https://github.com/Vinay-hack47")
        }
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = true,
        drawerContent = {
            ModalDrawerSheet {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(250.dp)
                        .padding(16.dp)
                ) {

                    Spacer(modifier = Modifier.height(16.dp))

                    drawerItems.forEach { item ->
                        Divider()

                        NavigationDrawerItem(
                            label = { Text(item.title) },
                            selected = false,
                            icon = item.icon,
                            onClick = {
                                coroutineScope.launch {
                                    drawerState.close()
                                }
                                item.action()
                            }
                        )
                    }
                }
            }
        }
    ) {

        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection),

            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Book Library",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )
                        }
                    },

                    navigationIcon = {
                        IconButton(
                            onClick = {
                                coroutineScope.launch {
                                    drawerState.open()
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Open Drawer"
                            )
                        }
                    },

                    scrollBehavior = scrollBehavior
                )
            }

        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                TabScreen(navHostController = navHostController)
            }
        }
    }
}