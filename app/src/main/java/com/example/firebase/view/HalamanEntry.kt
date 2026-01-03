package com.example.firebase.view

import com.example.firebase.viewmodel.EntryViewModel
import com.google.errorprone.annotations.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntrySiswaBody(
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
}