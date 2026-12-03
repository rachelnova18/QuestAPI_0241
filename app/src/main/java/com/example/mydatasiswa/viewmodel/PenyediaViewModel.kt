package com.example.mydatasiswa.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mydatasiswa.repositori.AplikasiDataSiswa
import com.example.mydatasiswa.viewmodel.DetailViewModel
import com.example.mydatasiswa.viewmodel.EditViewModel
import com.example.mydatasiswa.viewmodel.EntryViewModel
import com.example.mydatasiswa.viewmodel.HomeViewModel

fun CreationExtras.aplikasiDataSiswa(): AplikasiDataSiswa = (
        this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiDataSiswa
        )


}