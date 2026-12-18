package id.daffamachfud.minipos.core.domain.pricing

import id.daffamachfud.minipos.core.model.Money

object TaxCalculator {
    private const val MIN_PERCENT = 0
    private const val MAX_PERCENT = 100

    fun calculate(taxableBase: Money, percent: Int): Money {
        require(percent in MIN_PERCENT..MAX_PERCENT) {
            "Tax percent must be between $MIN_PERCENT and $MAX_PERCENT"
        }
        require(taxableBase.amount >= 0) { "Taxable base must not be negative" }

        return Money(
            amount = taxableBase.amount * percent / MAX_PERCENT,
            currency = taxableBase.currency,
        )
    }
}
