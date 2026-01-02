package com.example.firebase.view.controllNavigasi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(), modifier: Modifier
) {
    HostNavigasi(navController = navController)
}