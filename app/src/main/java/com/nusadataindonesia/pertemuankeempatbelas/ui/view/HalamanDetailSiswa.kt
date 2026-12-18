package com.nusadataindonesia.pertemuankeempatbelas.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.nusadataindonesia.pertemuankeempatbelas.ui.viewmodel.SiswaViewModel

@Composable
fun HalamanDetailSiswa(id: Long, model: SiswaViewModel, kembali: () -> Unit, edit: () -> Unit) {
    var konfirmasiHapus by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(model, id) { model.bacaSiswa(id) }
    LaunchedEffect(model.selesai) { if (model.selesai) kembali() }

    BingkaiSiswa("Detail Siswa", kembali) {
        if (model.sibuk) CircularProgressIndicator()
        PesanKesalahan(model.pesan)
        val siswa = model.siswa
        if (siswa != null) {
            Text(siswa.nama, style = MaterialTheme.typography.headlineSmall)
            Text("Alamat: ${siswa.alamat}")
            Text("Telepon: ${siswa.telpon}")
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = edit, enabled = !model.sibuk) { Text("Edit") }
                OutlinedButton(onClick = { konfirmasiHapus = true }, enabled = !model.sibuk) {
                    Text("Hapus")
                }
            }
        } else if (model.pesan != null) {
            Button(onClick = { model.bacaSiswa(id) }) { Text("Coba lagi") }
        }
        if (siswa != null && konfirmasiHapus) {
            AlertDialog(
                onDismissRequest = { konfirmasiHapus = false },
                title = { Text("Hapus siswa?") },
                text = { Text("Data ${siswa.nama} akan dihapus dari daftar siswa.") },
                confirmButton = {
                    TextButton(onClick = {
                        konfirmasiHapus = false
                        model.hapus(id)
                    }) { Text("Hapus") }
                },
                dismissButton = {
                    TextButton(onClick = { konfirmasiHapus = false }) { Text("Batal") }
                }
            )
        }
    }
}
