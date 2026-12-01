package com.example.ktck_2415053122337_hoangdinhvinhquang

object QuyTacDon_2337 {
    fun taoMaDon_2337(soThuTu: Int): String {
        return  "D$soThuTu"
    }
    fun phanLoai_2337(soLuong: Int): String {
        return when (soLuong) {
            in 1..3 -> "Đơn nhỏ"
            in 4..6 -> "Đơn vừa"
            in 7..9 -> "Đơn lớn"
            else -> "Không hợp lệ"
        }
    }
}