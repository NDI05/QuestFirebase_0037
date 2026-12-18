package com.nusadataindonesia.pertemuankeempatbelas.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.res.stringResource
import com.nusadataindonesia.pertemuankeempatbelas.view.route.DestinasiEdit
import com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel.EditViewModel

@Composable
fun EditSiswaScreen(id: Long, model: EditViewModel, kembali: () -> Unit) {
    LaunchedEffect(model, id) { model.bacaSiswa(id) }
    HalamanFormulirSiswa(
        judul = stringResource(DestinasiEdit.titleRes),
        model = model,
        kembali = kembali,
        siap = model.siap,
        muatUlang = { model.bacaSiswa(id) }
    )
}
