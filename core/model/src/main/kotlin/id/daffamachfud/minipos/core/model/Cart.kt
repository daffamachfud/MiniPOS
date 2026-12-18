package id.daffamachfud.minipos.core.model

data class Cart(
    val items: List<CartItem> = emptyList(),
)
