package id.daffamachfud.minipos.core.data.catalog

import id.daffamachfud.minipos.core.model.Money
import id.daffamachfud.minipos.core.model.Product

object ProductSeedData {
    val products: List<Product> = listOf(
        Product(
            id = "air-mineral",
            name = "Air Mineral",
            price = Money(5_000),
            stock = 50,
        ),
        Product(
            id = "kopi-tubruk",
            name = "Kopi Tubruk",
            price = Money(15_000),
            stock = 20,
        ),
        Product(
            id = "roti-bakar",
            name = "Roti Bakar",
            price = Money(12_000),
            stock = 15,
        ),
        Product(
            id = "teh-manis",
            name = "Teh Manis",
            price = Money(8_000),
            stock = 25,
        ),
    )
}
