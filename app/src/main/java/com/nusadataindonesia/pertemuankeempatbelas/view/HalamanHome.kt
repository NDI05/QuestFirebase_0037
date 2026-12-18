package com.nusadataindonesia.pertemuankeempatbelas.view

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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Phone
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.nusadataindonesia.pertemuankeempatbelas.R
import com.nusadataindonesia.pertemuankeempatbelas.view.route.DestinasiHome
import com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel.HomeViewModel
import com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel.StatusUiSiswa

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(model: HomeViewModel, tambah: () -> Unit, buka: (Long) -> Unit) {
    LaunchedEffect(model) { model.loadSiswa() }
    val scroll = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    val status = model.statusUiSiswa
    Scaffold(
        modifier = Modifier.nestedScroll(scroll.nestedScrollConnection),
        topBar = { SiswaTopAppBar(stringResource(DestinasiHome.titleRes), false, scrollBehavior = scroll) },
        floatingActionButton = {
            FloatingActionButton(onClick = tambah, shape = MaterialTheme.shapes.medium) {
                Icon(Icons.Default.Add, stringResource(R.string.entry_siswa))
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentAlignment = Alignment.Center
        ) {
            when (status) {
                StatusUiSiswa.Loading -> {
                    val loading = stringResource(R.string.loading)
                    CircularProgressIndicator(modifier = Modifier.semantics { contentDescription = loading })
                }
                StatusUiSiswa.Error -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(stringResource(R.string.gagal))
                    PesanKesalahan(model.pesan)
                    Button(onClick = model::loadSiswa) { Text(stringResource(R.string.retry)) }
                }
                is StatusUiSiswa.Success -> if (status.siswa.isEmpty()) {
                    Text(stringResource(R.string.deskripsi_no_item), modifier = Modifier.padding(16.dp))
                } else LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 16.dp, top = 12.dp, end = 16.dp, bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(status.siswa) { siswa ->
                        Card(Modifier.fillMaxWidth().clickable { buka(siswa.id) }) {
                            Column(
                                Modifier.padding(dimensionResource(R.dimen.padding_large)),
                                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(siswa.nama, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                                    Icon(Icons.Default.Phone, contentDescription = null)
                                    Text(siswa.telpon)
                                }
                                Text(siswa.alamat, style = MaterialTheme.typography.titleMedium)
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
            SiswaTopAppBar(title = judul, canNavigateBack = true, navigateUp = kembali)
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
