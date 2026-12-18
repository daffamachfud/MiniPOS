package id.daffamachfud.minipos.core.domain.pricing

import id.daffamachfud.minipos.core.model.Money

object TaxCalculator {
    fun calculate(taxableBase: Money, percent: Int): Money {
        require(percent in 0..100) { "Tax percent must be between 0 and 100" }
        require(taxableBase.amount >= 0) { "Taxable base must not be negative" }

        return Money(
            amount = taxableBase.amount * percent / 100,
            currency = taxableBase.currency,
        )
    }
}
