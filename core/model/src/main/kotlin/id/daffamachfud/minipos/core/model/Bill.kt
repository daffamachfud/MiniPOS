package id.daffamachfud.minipos.core.model

data class Bill(
    val subtotal: Money,
    val discount: Money,
    val tax: Money,
    val rounding: Money,
    val grandTotal: Money,
)
