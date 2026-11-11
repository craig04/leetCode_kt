package cn_solution

private fun maximumSaleItems(items: Array<IntArray>, budget: Int): Int {
    val n = items.size
    var min = Int.MAX_VALUE
    val dp = IntArray(budget + 1)
    for (i in 0 until n) {
        val (factor, price) = items[i]
        min = minOf(min, price)
        val cnt = items.count { it[0] % factor == 0 }
        for (j in budget downTo price)
            dp[j] = maxOf(dp[j], dp[j - price] + cnt)
    }
    return (0..budget).maxOf { dp[it] + (budget - it) / min }
}