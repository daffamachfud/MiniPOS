package id.daffamachfud.minipos.core.domain.pricing

import id.daffamachfud.minipos.core.model.Money
import id.daffamachfud.minipos.core.model.RoundingConfig
import id.daffamachfud.minipos.core.model.RoundingMode

object RoundingCalculator {
    fun calculate(amount: Money, config: RoundingConfig): Money {
        val unit = config.unit
        val remainder = amount.amount % unit

        val adjustment = when (config.mode) {
            RoundingMode.NONE -> 0L
            RoundingMode.UP -> if (remainder == 0L) 0L else unit - remainder
            RoundingMode.DOWN -> -remainder
            RoundingMode.NEAREST -> when {
                remainder == 0L -> 0L
                remainder * 2 < unit -> -remainder
                remainder * 2 > unit -> unit - remainder
                else -> unit - remainder
            }
        }

        return Money(adjustment, amount.currency)
    }
}
