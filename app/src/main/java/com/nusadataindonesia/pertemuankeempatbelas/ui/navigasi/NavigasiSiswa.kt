package com.nusadataindonesia.pertemuankeempatbelas.ui.navigasi

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nusadataindonesia.pertemuankeempatbelas.ui.view.HalamanDaftarSiswa
import com.nusadataindonesia.pertemuankeempatbelas.ui.view.HalamanDetailSiswa
import com.nusadataindonesia.pertemuankeempatbelas.ui.view.HalamanFormulirSiswa

@Composable
fun NavigasiSiswa() {
    val nav = rememberNavController()
    val kembali: () -> Unit = { nav.popBackStack() }
    val argumenId = listOf(navArgument("id") { type = NavType.LongType })

    NavHost(navController = nav, startDestination = "daftar") {
        composable("daftar") {
            HalamanDaftarSiswa(
                model = viewModel(),
                tambah = { nav.navigate("tambah") },
                buka = { id -> nav.navigate("detail/$id") }
            )
        }
        composable("tambah") {
            HalamanFormulirSiswa(id = null, model = viewModel(), kembali = kembali)
        }
        composable("detail/{id}", arguments = argumenId) { entri ->
            val id = checkNotNull(entri.arguments).getLong("id")
            HalamanDetailSiswa(
                id = id,
                model = viewModel(),
                kembali = kembali,
                edit = { nav.navigate("edit/$id") }
            )
        }
        composable("edit/{id}", arguments = argumenId) { entri ->
            val id = checkNotNull(entri.arguments).getLong("id")
            HalamanFormulirSiswa(id = id, model = viewModel(), kembali = kembali)
        }
    }
}
