package com.nusadataindonesia.pertemuankeempatbelas.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import com.nusadataindonesia.pertemuankeempatbelas.R
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.DetailSiswa
import com.nusadataindonesia.pertemuankeempatbelas.view.route.DestinasiEntry
import com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel.EntryViewModel
import com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel.FormulirSiswaViewModel

@Composable
fun EntrySiswaScreen(model: EntryViewModel, kembali: () -> Unit) {
    HalamanFormulirSiswa(stringResource(DestinasiEntry.titleRes), model, kembali)
}

@Composable
internal fun HalamanFormulirSiswa(
    judul: String,
    model: FormulirSiswaViewModel,
    kembali: () -> Unit,
    siap: Boolean = true,
    muatUlang: () -> Unit = {}
) {
    LaunchedEffect(model.selesai) { if (model.selesai) kembali() }

    BingkaiSiswa(judul, kembali) {
        if (model.sibuk) CircularProgressIndicator()
        PesanKesalahan(model.pesan)
        if (siap) {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_large))
            ) {
                FormTambahSiswa(model.uiStateSiswa.detailSiswa, model::updateUiState, !model.sibuk)
                Button(
                    onClick = model::simpan,
                    enabled = model.uiStateSiswa.isEntryValid && !model.sibuk && !model.selesai,
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier.fillMaxWidth()
                ) { Text(stringResource(R.string.btn_submit)) }
            }
        } else if (model.pesan != null) {
            Button(onClick = muatUlang) { Text(stringResource(R.string.retry)) }
        }
    }
}

@Composable
private fun FormTambahSiswa(detail: DetailSiswa, ubah: (DetailSiswa) -> Unit, enabled: Boolean) {
    Column(verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))) {
        OutlinedTextField(
            value = detail.nama,
            onValueChange = { ubah(detail.copy(nama = it)) },
            label = { Text(stringResource(R.string.nama)) },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = true
        )
        OutlinedTextField(
            value = detail.alamat,
            onValueChange = { ubah(detail.copy(alamat = it)) },
            label = { Text(stringResource(R.string.alamat)) },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = true
        )
        OutlinedTextField(
            value = detail.telpon,
            onValueChange = { ubah(detail.copy(telpon = it)) },
            label = { Text(stringResource(R.string.telpon)) },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            enabled = enabled,
            singleLine = true
        )
        Text(stringResource(R.string.required_field))
    }
}
