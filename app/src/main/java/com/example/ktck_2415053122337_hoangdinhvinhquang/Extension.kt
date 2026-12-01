package com.example.ktck_2415053122337_hoangdinhvinhquang

class Extension {
    fun String.chuanHoaTen_2337(): String{
        return this.trim()
    }
    fun String.vietTatTen_2337(): String {
        val ten_2337 = this.trim()
        if (ten_2337.isEmpty()) {
            return ""
        }
        return ten_2337
    }
}