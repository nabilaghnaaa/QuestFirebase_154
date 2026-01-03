package com.example.firebase.viewmodel

import androidx.lifecycle.ViewModelProvider

fun CreationExtras.aplikasiDataSiswa():AplikasiDataSiswa = (
        this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
            AplikasiDataSiswa
        )
object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(aplikasiDataSiswa().container.repositorySiswa)
        }
        initializer {
            EntryViewModel(aplikasiDataSiswa().container.repositorySiswa)
        }
    }
}