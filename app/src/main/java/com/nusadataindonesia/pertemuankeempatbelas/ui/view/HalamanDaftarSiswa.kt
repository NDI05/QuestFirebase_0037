package com.nusadataindonesia.pertemuankeempatbelas.ui.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nusadataindonesia.pertemuankeempatbelas.ui.viewmodel.SiswaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanDaftarSiswa(model: SiswaViewModel, tambah: () -> Unit, buka: (Long) -> Unit) {
    LaunchedEffect(model) { model.bacaDaftar() }
    Scaffold(
        topBar = { TopAppBar(title = { Text("Daftar Siswa") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = tambah) {
                Text("Tambah siswa", modifier = Modifier.padding(horizontal = 16.dp))
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentAlignment = Alignment.Center
        ) {
            when {
                model.sibuk -> CircularProgressIndicator()
                model.pesan != null -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    PesanKesalahan(model.pesan)
                    Button(onClick = model::bacaDaftar) { Text("Coba lagi") }
                }
                model.daftar.isEmpty() -> Text("Belum ada data siswa.")
                else -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 16.dp, top = 12.dp, end = 16.dp, bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(model.daftar) { siswa ->
                        Card(Modifier.fillMaxWidth().clickable { buka(siswa.id) }) {
                            Column(Modifier.padding(16.dp)) {
                                Text(siswa.nama, style = MaterialTheme.typography.titleMedium)
                                Text(siswa.alamat)
                                Text(siswa.telpon)
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun BingkaiSiswa(
    judul: String,
    kembali: () -> Unit,
    isi: @Composable ColumnScope.() -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(judul) },
                navigationIcon = { TextButton(onClick = kembali) { Text("Kembali") } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = isi
        )
    }
}

@Composable
internal fun PesanKesalahan(pesan: String?) {
    if (pesan != null) {
        Text(pesan, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(8.dp))
    }
}
