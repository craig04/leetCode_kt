package cn_solution

fun countPyramids(grid: Array<IntArray>): Int {
    val n = grid.size
    val m = grid.first().size
    fun count(): Int {
        val dp = Array(n + 1) { IntArray(m + 2) }
        var ans = 0
        for (i in 0 until n)
            for (j in 0 until m) {
                if (grid[i][j] != 0) {
                    dp[i + 1][j + 1] = minOf(dp[i][j], dp[i][j + 1], dp[i][j + 2]) + 1
                    ans += dp[i + 1][j + 1] - 1
                }
            }
        return ans
    }

    val cnt = count()
    grid.reverse()
    return cnt + count()
}