package com.nonthakorn.nonochanomapp.models

data class Order(
    val id: String,
    val dateTime: String,
    val statusEn: String,
    val statusTh: String,
    val statusColor: Int,
    val menuEn: String,
    val menuTh: String,
    val menuSizeEn: String,
    val menuSizeTh: String,
    val toppingsEn: String,
    val toppingsTh: String,
    val imageResource: Int,
    val price: Double = 0.0
) {
    // Helper functions to get localized content
    fun getStatus(isEnglish: Boolean): String {
        return if (isEnglish) statusEn else statusTh
    }

    fun getMenu(isEnglish: Boolean): String {
        return if (isEnglish) menuEn else menuTh
    }

    fun getMenuSize(isEnglish: Boolean): String {
        return if (isEnglish) menuSizeEn else menuSizeTh
    }

    fun getToppings(isEnglish: Boolean): String {
        return if (isEnglish) toppingsEn else toppingsTh
    }
}