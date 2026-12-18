package id.daffamachfud.minipos.core.model

data class Money(
    val amount: Long,
    val currency: Currency = Currency.IDR,
) {
    operator fun plus(other: Money): Money {
        requireSameCurrency(other)
        return copy(amount = amount + other.amount)
    }

    operator fun minus(other: Money): Money {
        requireSameCurrency(other)
        return copy(amount = amount - other.amount)
    }

    operator fun times(quantity: Int): Money {
        requireNonNegativeQuantity(quantity)
        return copy(amount = amount * quantity)
    }

    private fun requireNonNegativeQuantity(quantity: Int) {
        require(quantity >= 0) { "Money quantity must not be negative" }
    }

    private fun requireSameCurrency(other: Money) {
        require(currency == other.currency) {
            "Cannot operate on Money with different currencies: $currency and ${other.currency}"
        }
    }
}
