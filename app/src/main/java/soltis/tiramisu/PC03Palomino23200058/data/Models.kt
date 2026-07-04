package soltis.tiramisu.PC03Palomino23200058.data

data class ExchangeRateResponse(
    val base: String,
    val results: Map<String, Double>,
    val updated: String? = null
)
