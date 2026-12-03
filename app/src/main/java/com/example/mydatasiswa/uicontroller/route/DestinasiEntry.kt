package com.example.mydatasiswa.uicontroller.route

import com.example.mydatasiswa.R

interface DestinasiNavigasi {
    val route: String
    val titleRes: Int
}

object DestinasiEntry : DestinasiNavigasi {
    override val route = "entry"
    override val titleRes = R.string.entry_siswa
}
