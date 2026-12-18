package com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.nusadataindonesia.pertemuankeempatbelas.repositori.AplikasiDataSiswa

fun CreationExtras.aplikasiDataSiswa(): AplikasiDataSiswa =
    this[APPLICATION_KEY] as AplikasiDataSiswa

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { HomeViewModel(aplikasiDataSiswa().container.repositorySiswa) }
        initializer { EntryViewModel(aplikasiDataSiswa().container.repositorySiswa) }
        initializer { DetailViewModel(aplikasiDataSiswa().container.repositorySiswa) }
        initializer { EditViewModel(aplikasiDataSiswa().container.repositorySiswa) }
    }
}
