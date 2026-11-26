package com.example.mydatasiswa.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@SerialName("telpon")
@Serializable
data class DataSiswa(
    val id: Int,
    val nama: String,
    val alamat: String,
    val telpon: String
)