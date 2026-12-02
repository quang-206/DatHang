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

object QuyTacVe_2231 {
    fun taoMaVe_2231(n: Int) = "V$n"
    fun donGiaPhong_2231(loai: String )= when(loai) {
        "2D" -> 60000
        "3D" -> 90000
        "IMAX" -> 120000
        else -> 0
    }
    fun phanLoaiVe_2231(soVe:Int) = when(soVe){
        in 1..2 -> "Ve le"
        in 3..5 ->" Nhom ban"
        in 6..8 ->"Gia dinh"
        else -> "Khong hop le"
    }
    fun tinhTienGoc_2231(
      loai: String,
      soVe: Int,
      laSang: Boolean,
      coBap: Boolean
    ): Int {
        val giam = if(laSang) 10000 else 0
        val gia = donGiaPhong_2231(loai) - giam
        val bap = if(coBap) 45000 else 0
        return gia * soVe + bap
    }
}