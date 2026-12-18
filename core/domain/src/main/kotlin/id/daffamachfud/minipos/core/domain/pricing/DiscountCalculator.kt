package id.daffamachfud.minipos.core.domain.pricing

import id.daffamachfud.minipos.core.model.Money

object DiscountCalculator {
    private const val MIN_PERCENT = 0
    private const val MAX_PERCENT = 100

    fun calculate(
        subtotal: Money,
        percent: Int = 0,
        nominal: Money = Money(0),
    ): Money {
        require(percent in MIN_PERCENT..MAX_PERCENT) {
            "Discount percent must be between $MIN_PERCENT and $MAX_PERCENT"
        }
        require(nominal.amount >= 0) { "Discount nominal must not be negative" }
        require(subtotal.currency == nominal.currency) {
            "Cannot discount Money with different currencies: ${subtotal.currency} and ${nominal.currency}"
        }

        val percentDiscount = Money(
            amount = subtotal.amount * percent / MAX_PERCENT,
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
