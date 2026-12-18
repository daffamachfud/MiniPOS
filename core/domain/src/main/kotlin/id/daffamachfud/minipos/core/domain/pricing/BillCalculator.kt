package id.daffamachfud.minipos.core.domain.pricing

import id.daffamachfud.minipos.core.domain.cart.CartCalculator
import id.daffamachfud.minipos.core.model.Bill
import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.Money
import id.daffamachfud.minipos.core.model.RoundingConfig
import id.daffamachfud.minipos.core.model.RoundingMode

object BillCalculator {
    fun calculate(
        cart: Cart,
        discountPercent: Int = 0,
        discountNominal: Money = Money(0),
        taxPercent: Int = 0,
        roundingConfig: RoundingConfig = RoundingConfig(mode = RoundingMode.NONE),
    ): Bill {
        val subtotal = CartCalculator.subtotal(cart)
        val discount = DiscountCalculator.calculate(
            subtotal = subtotal,
            percent = discountPercent,
            nominal = discountNominal,
        )
        val taxableBase = subtotal - discount
        val tax = TaxCalculator.calculate(
            taxableBase = taxableBase,
            percent = taxPercent,
        )
        val amountBeforeRounding = taxableBase + tax
        val rounding = RoundingCalculator.calculate(
            amount = amountBeforeRounding,
            config = roundingConfig,
        )
        val grandTotal = amountBeforeRounding + rounding

        return Bill(
            subtotal = subtotal,
            discount = discount,
            tax = tax,
            rounding = rounding,
            grandTotal = grandTotal,
        )
    }
}
