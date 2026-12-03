package com.example.praktikum9.uicontroller.route

import com.example.praktikum9.R

object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"

    override val titleRes = R.string.detail_siswa

    const val siswaIdArg = "idSiswa"

    val routeWithArgs = "$route/{$siswaIdArg}"
}