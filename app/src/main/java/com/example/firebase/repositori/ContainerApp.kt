package com.example.firebase.repositori

interface ContainerApp {
    val repositorySiswa: RepositorySiswa
}

class DefaultAppContainer : ContainerApp {
    override val repositorySiswa: RepositorySiswa by lazy {
        FirebaseRepositorySiswa()
    }
}