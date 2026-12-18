package id.daffamachfud.minipos.core.model

data class Product(
    val id: String,
    val name: String,
    val price: Money,
    val stock: Int,
) {
    init {
        require(id.isNotBlank()) { "Product id must not be blank" }
        require(name.isNotBlank()) { "Product name must not be blank" }
        require(stock >= 0) { "Product stock must not be negative" }
        require(price.amount >= 0) { "Product price must not be negative" }
    }
}
