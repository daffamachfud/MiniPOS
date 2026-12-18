package id.daffamachfud.minipos.core.model

data class RoundingConfig(
    val mode: RoundingMode = RoundingMode.NEAREST,
    val unit: Long = 100,
) {
    init {
        require(unit > 0) { "Rounding unit must be greater than 0" }
    }
}
