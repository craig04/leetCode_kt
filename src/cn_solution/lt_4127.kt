package cn_solution

fun maxRevenue(positions: IntArray, revenue: IntArray, gap: Int, boost: Int): Long {
    val n = positions.size
    val dp = Array(n + 1) { LongArray(3) }
    dp[0][0] = 0
    var i = 0
    var j = 0
    for (k in 0 until n) {
        val pos = positions[k]
        while (pos - positions[i] >= gap)
            i++
        while (pos - positions[j] >= gap * 2)
            j++
        val rev = revenue[k]
        dp[k + 1][0] = maxOf(dp[k][0], dp[i][0] + rev)
        dp[k + 1][1] = maxOf(dp[k][1], dp[j][0] + rev * 1L * boost)
        dp[k + 1][2] = maxOf(dp[k][2], dp[i][2] + rev, dp[j][1] + rev)
    }
    return dp[n].max()
}