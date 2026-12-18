package com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.DetailSiswa
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.Siswa
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.UIStateSiswa
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.toDataSiswa
import com.nusadataindonesia.pertemuankeempatbelas.repositori.RepositorySiswa

abstract class FormulirSiswaViewModel : OperasiSiswaViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set
    var selesai by mutableStateOf(false)
        private set

    fun updateUiState(detail: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detail,
            isEntryValid = detail.nama.isNotBlank() &&
                detail.alamat.isNotBlank() && detail.telpon.isNotBlank()
        )
    }

    fun simpan() {
        if (!uiStateSiswa.isEntryValid || selesai) return
        val detail = uiStateSiswa.detailSiswa
        val data = detail.copy(
            nama = detail.nama.trim(),
            alamat = detail.alamat.trim(),
            telpon = detail.telpon.trim()
        ).toDataSiswa()
        jalankan {
            simpanData(data)
            selesai = true
        }
    }

    protected abstract suspend fun simpanData(siswa: Siswa)
}

class EntryViewModel(private val repositorySiswa: RepositorySiswa) : FormulirSiswaViewModel() {
    override suspend fun simpanData(siswa: Siswa) = repositorySiswa.postDataSiswa(siswa)
}
