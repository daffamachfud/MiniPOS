package id.daffamachfud.minipos.core.data.catalog

import id.daffamachfud.minipos.core.database.ProductEntity
import id.daffamachfud.minipos.core.model.Currency
import id.daffamachfud.minipos.core.model.Money
import id.daffamachfud.minipos.core.model.Product

object ProductMapper {
    fun toDomain(entity: ProductEntity): Product {
        return Product(
            id = entity.id,
            name = entity.name,
            price = Money(
                amount = entity.priceAmount,
                currency = Currency.valueOf(entity.priceCurrency),
            ),
            stock = entity.stock,
        )
    }

    fun toEntity(product: Product): ProductEntity {
        return ProductEntity(
            id = product.id,
            name = product.name,
            priceAmount = product.price.amount,
            priceCurrency = product.price.currency.name,
            stock = product.stock,
        )
    }
}
