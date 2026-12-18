package com.nusadataindonesia.pertemuankeempatbelas.view.route

import com.nusadataindonesia.pertemuankeempatbelas.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}
