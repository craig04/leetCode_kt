package cn_solution

private fun minCost(grid: Array<IntArray>): Int {
    val n = grid.size
    val m = grid[0].size
    var pre = Array(m + 1) { BooleanArray(1024) }
    var cur = Array(m + 1) { BooleanArray(1024) }
    pre[1][0] = true
    for (i in 0 until n) {
        for (j in 0 until m) {
            val x = grid[i][j]
            for (k in 0 until 1024)
                cur[j + 1][k] = cur[j][k xor x] or pre[j + 1][k xor x]
        }
        val tmp = pre
        pre = cur
        cur = tmp
    }
    return pre[m].indexOfFirst { it }
}