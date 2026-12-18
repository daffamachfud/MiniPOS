package id.daffamachfud.minipos.core.domain.pricing

import id.daffamachfud.minipos.core.model.Money

object DiscountCalculator {
    fun calculate(
        subtotal: Money,
        percent: Int = 0,
        nominal: Money = Money(0),
    ): Money {
        require(percent in 0..100) { "Discount percent must be between 0 and 100" }
        require(nominal.amount >= 0) { "Discount nominal must not be negative" }
        require(subtotal.currency == nominal.currency) {
            "Cannot discount Money with different currencies: ${subtotal.currency} and ${nominal.currency}"
        }

        val percentDiscount = Money(
            amount = subtotal.amount * percent / 100,
            currency = subtotal.currency,
        )
        val remaining = subtotal - percentDiscount
        val appliedNominal = Money(
            amount = minOf(nominal.amount, remaining.amount),
            currency = subtotal.currency,
        )

        return percentDiscount + appliedNominal
    }
}
