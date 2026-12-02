package com.example.dathang_2415053122231

data class VePhim (
    val maVe_2231: String,
    val tenKhach_2231: String,
    val soVe_2231: Int,
    val loaiPhong_2231: String,
    val laSuatSang_2231: Boolean,
    val coBapNuoc_2231: Boolean,
    val tenVietTat_2231: String,
    val nhomKhach_2231: String
)
fun String.chuanHoaTen_2231(): String =
    trim().replace(Regex("\\s+"), "")
fun String.vietTatTen_2231(): String = trim()
    .split(Regex("\\s+"))
    .filter {it.isNotEmpty()}
    .joinToString ("") {it[0].uppercase()}