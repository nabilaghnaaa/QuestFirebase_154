package com.example.firebase.repositori

import android.app.Application

interface ContainerApp {
    val repositorySiswa: RepositorySiswa
}

class DefaultAppContainer : ContainerApp {
    override val repositorySiswa: RepositorySiswa by lazy {
        FirebaseRepositorySiswa()
    }
}

class AplikasiDataSiswa : Application() {
    lateinit var containerApp: ContainerApp
    override fun onCreate(){
        super.onCreate()
        this.containerApp = DefaultAppContainer()
    }
}