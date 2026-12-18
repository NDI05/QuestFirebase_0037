package com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.Siswa
import com.nusadataindonesia.pertemuankeempatbelas.repositori.RepositorySiswa

class DetailViewModel(private val repositorySiswa: RepositorySiswa) : OperasiSiswaViewModel() {
    var siswa by mutableStateOf<Siswa?>(null)
        private set
    var selesai by mutableStateOf(false)
        private set

    fun bacaSiswa(id: Long) = jalankan {
        siswa = checkNotNull(repositorySiswa.getSatuSiswa(id)) { "Data siswa tidak ditemukan." }
    }

    fun hapus(id: Long) = jalankan {
        repositorySiswa.hapusSatuSiswa(id)
        selesai = true
    }
}
