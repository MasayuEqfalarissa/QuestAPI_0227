package com.example.praktikum9.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.praktikum9.repositori.RepositoryDataSiswa
import com.example.praktikum9.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel (savedStateHandle: SavedStateHandle, private val repositoriDataSiswa: RepositoryDataSiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])
    init {
        viewModelScope.launch {
            uiStateSiswa = repositoriDataSiswa.getSatuSiswa(idSiswa)
                .toUIStateSiswa(true)
        }
    }
}