package com.nusadataindonesia.pertemuankeempatbelas.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.nusadataindonesia.pertemuankeempatbelas.ui.viewmodel.SiswaViewModel

@Composable
fun HalamanFormulirSiswa(id: Long?, model: SiswaViewModel, kembali: () -> Unit) {
    LaunchedEffect(model, id) { if (id != null) model.bacaSiswa(id) }
    LaunchedEffect(model.selesai) { if (model.selesai) kembali() }

    BingkaiSiswa(if (id == null) "Tambah Siswa" else "Edit Siswa", kembali) {
        if (model.sibuk) CircularProgressIndicator()
        PesanKesalahan(model.pesan)
        if (id != null && model.siswa == null) {
            if (model.pesan != null) {
                Button(onClick = { model.bacaSiswa(id) }) { Text("Coba lagi") }
            }
        } else {
            val formulir = model.formulir
            val detail = formulir.detailSiswa
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = detail.nama,
                    onValueChange = { model.ubahFormulir(detail.copy(nama = it)) },
                    label = { Text("Nama") },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !model.sibuk,
                    singleLine = true
                )
                OutlinedTextField(
                    value = detail.alamat,
                    onValueChange = { model.ubahFormulir(detail.copy(alamat = it)) },
                    label = { Text("Alamat") },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !model.sibuk
                )
                OutlinedTextField(
                    value = detail.telpon,
                    onValueChange = { model.ubahFormulir(detail.copy(telpon = it)) },
                    label = { Text("Nomor telepon") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    enabled = !model.sibuk,
                    singleLine = true
                )
                Button(
                    onClick = { model.simpan(id) },
                    enabled = formulir.isEntryValid && !model.sibuk && !model.selesai,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Simpan") }
            }
        }
    }
}
