package com.nusadataindonesia.pertemuankeempatbelas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nusadataindonesia.pertemuankeempatbelas.view.controllNavigasi.DataSiswaApp
import com.nusadataindonesia.pertemuankeempatbelas.ui.theme.PertemuanKeempatBelasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PertemuanKeempatBelasTheme {
                DataSiswaApp()
            }
        }
    }
}
