package com.example.firebase.viewmodel

sealed interface StatusUiSiswa {
    data class Success(val siswa: List<Siswa> = listOf()) : StatusUiSiswa
    object Loading : StatusUiSiswa
    object Error : StatusUiSiswa
}
