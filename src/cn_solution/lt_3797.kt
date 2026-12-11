package cn_solution

fun numberOfRoutes(grid: Array<String>, d: Int): Int {
    val modulo = 1000_000_007
    val n = grid.size
    val m = grid[0].length
    var pre = LongArray(m)
    var cur = LongArray(m)
    for (j in 0 until m)
        if (grid[n - 1][j] == '.')
            pre[j] = 1
    val sum = LongArray(m + 1)
    for (i in n - 1 downTo 1) {
        for (j in 0 until m)
            sum[j + 1] = (sum[j] + pre[j]) % modulo
        for (j in 0 until m)
            if (grid[i][j] == '.')
                pre[j] = (sum[minOf(j + d, m - 1) + 1] - sum[maxOf(j - d, 0)] + modulo) % modulo
        for (j in 0 until m)
            sum[j + 1] = (sum[j] + pre[j]) % modulo
        for (j in 0 until m)
            if (grid[i - 1][j] == '#')
                cur[j] = 0
            else
                cur[j] = (sum[minOf(j + d - 1, m - 1) + 1] - sum[maxOf(j - d + 1, 0)] + modulo) % modulo
        val tmp = pre
        pre = cur
        cur = tmp
    }
    for (j in 0 until m)
        sum[j + 1] = sum[j] + pre[j]
    for (j in 0 until m)
        if (grid[0][j] == '.')
            pre[j] = (sum[minOf(j + d, m - 1) + 1] - sum[maxOf(j - d, 0)] + modulo) % modulo
    return pre.sum().mod(modulo)
}