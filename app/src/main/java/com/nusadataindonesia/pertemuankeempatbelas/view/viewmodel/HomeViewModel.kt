package com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.Siswa
import com.nusadataindonesia.pertemuankeempatbelas.repositori.RepositorySiswa

sealed interface StatusUiSiswa {
    data object Loading : StatusUiSiswa
    data object Error : StatusUiSiswa
    data class Success(val siswa: List<Siswa>) : StatusUiSiswa
}

class HomeViewModel(private val repositorySiswa: RepositorySiswa) : OperasiSiswaViewModel() {
    private var daftar by mutableStateOf<List<Siswa>?>(null)
    val statusUiSiswa: StatusUiSiswa
        get() = when {
            sibuk -> StatusUiSiswa.Loading
            pesan != null -> StatusUiSiswa.Error
            else -> daftar?.let(StatusUiSiswa::Success) ?: StatusUiSiswa.Loading
        }

    fun loadSiswa() = jalankan { daftar = repositorySiswa.getDataSiswa() }
}
