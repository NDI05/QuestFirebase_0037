package com.nusadataindonesia.pertemuankeempatbelas.view.controllNavigasi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nusadataindonesia.pertemuankeempatbelas.view.EditSiswaScreen
import com.nusadataindonesia.pertemuankeempatbelas.view.EntrySiswaScreen
import com.nusadataindonesia.pertemuankeempatbelas.view.HalamanDetailSiswa
import com.nusadataindonesia.pertemuankeempatbelas.view.HomeScreen
import com.nusadataindonesia.pertemuankeempatbelas.view.route.DestinasiDetail
import com.nusadataindonesia.pertemuankeempatbelas.view.route.DestinasiEdit
import com.nusadataindonesia.pertemuankeempatbelas.view.route.DestinasiEntry
import com.nusadataindonesia.pertemuankeempatbelas.view.route.DestinasiHome
import com.nusadataindonesia.pertemuankeempatbelas.view.viewmodel.PenyediaViewModel

@Composable
fun DataSiswaApp(modifier: Modifier = Modifier, navController: NavHostController = rememberNavController()) {
    HostNavigasi(navController, modifier)
}

@Composable
fun HostNavigasi(navController: NavHostController, modifier: Modifier = Modifier) {
    val kembali: () -> Unit = { navController.popBackStack() }

    NavHost(navController, startDestination = DestinasiHome.route, modifier = modifier) {
        composable(DestinasiHome.route) {
            HomeScreen(
                model = viewModel(factory = PenyediaViewModel.Factory),
                tambah = { navController.navigate(DestinasiEntry.route) },
                buka = { id -> navController.navigate("${DestinasiDetail.route}/$id") }
            )
        }
        composable(DestinasiEntry.route) {
            EntrySiswaScreen(model = viewModel(factory = PenyediaViewModel.Factory), kembali = kembali)
        }
        composable(
            DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) { type = NavType.LongType })
        ) { entri ->
            val id = checkNotNull(entri.arguments).getLong(DestinasiDetail.itemIdArg)
            HalamanDetailSiswa(
                id = id,
                model = viewModel(factory = PenyediaViewModel.Factory),
                kembali = kembali,
                edit = { navController.navigate("${DestinasiEdit.route}/$id") }
            )
        }
        composable(
            DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) { type = NavType.LongType })
        ) { entri ->
            val id = checkNotNull(entri.arguments).getLong(DestinasiEdit.itemIdArg)
            EditSiswaScreen(id, viewModel(factory = PenyediaViewModel.Factory), kembali)
        }
    }
}
