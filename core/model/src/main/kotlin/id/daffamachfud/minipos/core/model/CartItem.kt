package id.daffamachfud.minipos.core.model

data class CartItem(
    val productId: String,
    val name: String,
    val unitPrice: Money,
    val quantity: Int,
) {
    init {
        require(productId.isNotBlank()) { "Cart item productId must not be blank" }
        require(name.isNotBlank()) { "Cart item name must not be blank" }
        require(quantity >= 1) { "Cart item quantity must be at least 1" }
        require(unitPrice.amount >= 0) { "Cart item price must not be negative" }
    }
}
