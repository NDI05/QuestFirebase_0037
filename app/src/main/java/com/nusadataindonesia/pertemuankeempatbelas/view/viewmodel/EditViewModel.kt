package com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.Siswa
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.toDetailSiswa
import com.nusadataindonesia.pertemuankeempatbelas.repositori.RepositorySiswa

class EditViewModel(private val repositorySiswa: RepositorySiswa) : FormulirSiswaViewModel() {
    var siap by mutableStateOf(false)
        private set

    fun bacaSiswa(id: Long) {
        if (siap) return
        jalankan {
            val siswa = checkNotNull(repositorySiswa.getSatuSiswa(id)) { "Data siswa tidak ditemukan." }
            updateUiState(siswa.toDetailSiswa())
            siap = true
        }
    }

    override suspend fun simpanData(siswa: Siswa) = repositorySiswa.editSatuSiswa(siswa.id, siswa)
}
