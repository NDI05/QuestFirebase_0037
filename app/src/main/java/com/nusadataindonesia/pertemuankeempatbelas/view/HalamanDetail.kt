package com.nusadataindonesia.pertemuankeempatbelas.view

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
import androidx.compose.ui.res.stringResource
import com.nusadataindonesia.pertemuankeempatbelas.R
import com.nusadataindonesia.pertemuankeempatbelas.view.route.DestinasiDetail
import com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel.DetailViewModel

@Composable
fun HalamanDetailSiswa(id: Long, model: DetailViewModel, kembali: () -> Unit, edit: () -> Unit) {
    var konfirmasiHapus by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(model, id) { model.bacaSiswa(id) }
    LaunchedEffect(model.selesai) { if (model.selesai) kembali() }

    BingkaiSiswa(stringResource(DestinasiDetail.titleRes), kembali) {
        if (model.sibuk) CircularProgressIndicator()
        PesanKesalahan(model.pesan)
        val siswa = model.siswa
        if (siswa != null) {
            Text(stringResource(R.string.nama1, siswa.nama), style = MaterialTheme.typography.headlineSmall)
            Text(stringResource(R.string.alamat1, siswa.alamat))
            Text(stringResource(R.string.telpon1, siswa.telpon))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = edit, enabled = !model.sibuk) { Text(stringResource(R.string.update)) }
                OutlinedButton(onClick = { konfirmasiHapus = true }, enabled = !model.sibuk) {
                    Text(stringResource(R.string.delete))
                }
            }
        } else if (model.pesan != null) {
            Button(onClick = { model.bacaSiswa(id) }) { Text(stringResource(R.string.retry)) }
        }
        if (siswa != null && konfirmasiHapus) {
            AlertDialog(
                onDismissRequest = { konfirmasiHapus = false },
                title = { Text(stringResource(R.string.attention)) },
                text = { Text(stringResource(R.string.tanya, siswa.nama)) },
                confirmButton = {
                    TextButton(onClick = {
                        konfirmasiHapus = false
                        model.hapus(id)
                    }) { Text(stringResource(R.string.yes)) }
                },
                dismissButton = {
                    TextButton(onClick = { konfirmasiHapus = false }) { Text(stringResource(R.string.no)) }
                }
            )
        }
    }
}
