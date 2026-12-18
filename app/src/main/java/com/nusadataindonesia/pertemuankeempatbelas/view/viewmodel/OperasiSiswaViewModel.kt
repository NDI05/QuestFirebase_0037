package com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

abstract class OperasiSiswaViewModel : ViewModel() {
    var sibuk by mutableStateOf(false)
        private set
    var pesan by mutableStateOf<String?>(null)
        private set

    protected fun jalankan(operasi: suspend () -> Unit) {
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
