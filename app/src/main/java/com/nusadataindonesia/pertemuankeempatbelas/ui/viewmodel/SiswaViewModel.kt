package com.nusadataindonesia.pertemuankeempatbelas.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.DetailSiswa
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.Siswa
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.UIStateSiswa
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.toDataSiswa
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.toDetailSiswa
import com.nusadataindonesia.pertemuankeempatbelas.repositori.FirebaseRepositorySiswa
import com.nusadataindonesia.pertemuankeempatbelas.repositori.RepositorySiswa
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class SiswaViewModel(
    private val repository: RepositorySiswa = FirebaseRepositorySiswa()
) : ViewModel() {
    var daftar by mutableStateOf(emptyList<Siswa>())
        private set
    var siswa by mutableStateOf<Siswa?>(null)
        private set
    var formulir by mutableStateOf(UIStateSiswa())
        private set
    var sibuk by mutableStateOf(false)
        private set
    var pesan by mutableStateOf<String?>(null)
        private set
    var selesai by mutableStateOf(false)
        private set

    fun bacaDaftar() = jalankan { daftar = repository.getDataSiswa() }

    fun bacaSiswa(id: Long) = jalankan {
        siswa = checkNotNull(repository.getSatuSiswa(id)) { "Data siswa tidak ditemukan." }
        ubahFormulir(checkNotNull(siswa).toDetailSiswa())
    }

    fun ubahFormulir(detail: DetailSiswa) {
        formulir = UIStateSiswa(
            detailSiswa = detail,
            isEntryValid = detail.nama.isNotBlank() &&
                detail.alamat.isNotBlank() && detail.telpon.isNotBlank()
        )
    }

    fun simpan(id: Long?) {
        if (!formulir.isEntryValid || selesai) return
        val detail = formulir.detailSiswa
        val data = detail.copy(
            nama = detail.nama.trim(),
            alamat = detail.alamat.trim(),
            telpon = detail.telpon.trim()
        ).toDataSiswa()
        jalankan {
            if (id == null) repository.postDataSiswa(data)
            else repository.editSatuSiswa(id, data)
            selesai = true
        }
    }

    fun hapus(id: Long) = jalankan {
        repository.hapusSatuSiswa(id)
        selesai = true
    }

    private fun jalankan(operasi: suspend () -> Unit) {
        if (sibuk) return
        sibuk = true
        pesan = null
        viewModelScope.launch {
            try {
                operasi()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                pesan = e.localizedMessage ?: "Operasi data siswa gagal."
            } finally {
                sibuk = false
            }
        }
    }
}
