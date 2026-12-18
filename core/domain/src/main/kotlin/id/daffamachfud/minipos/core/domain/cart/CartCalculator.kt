package id.daffamachfud.minipos.core.domain.cart

import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.CartItem
import id.daffamachfud.minipos.core.model.Money

object CartCalculator {
    fun lineTotal(item: CartItem): Money {
        return item.unitPrice * item.quantity
    }

    fun subtotal(cart: Cart): Money {
        if (cart.items.isEmpty()) return Money(0)
        return cart.items
            .map { item -> lineTotal(item) }
            .reduce { total, line -> total + line }
    }
}
