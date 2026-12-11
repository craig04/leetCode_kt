package cn_solution

fun gridGame(grid: Array<IntArray>): Long {
    val n = grid.first().size
    val suf = LongArray(n + 1)
    for (i in n - 1 downTo 0)
        suf[i] = grid[0][i] + suf[i + 1]
    var pre = 0L
    var ans = Long.MAX_VALUE
    for (i in 0 until n) {
        ans = minOf(ans, maxOf(pre, suf[i + 1]))
        pre += grid[1][i]
    }
    return ans
}