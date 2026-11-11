package cn_solution

fun minStepsToTarget(grid: Array<IntArray>, target: IntArray): Int {
    val n = grid.size
    val m = grid.first().size
    val q = ArrayDeque<IntArray>()
    val vis = Array(n) { BooleanArray(m) }
    val dir = arrayOf(
        intArrayOf(-1, 0), intArrayOf(0, 1), intArrayOf(1, 0), intArrayOf(-0, -1)
    )
    for (i in 0 until n)
        for (j in 0 until m)
            if (i == 0 && grid[i][j] and 1 != 0 ||
                j == 0 && grid[i][j] and 8 != 0 ||
                i == n - 1 && grid[i][j] and 4 != 0 ||
                j == m - 1 && grid[i][j] and 2 != 0
            ) {
                vis[i][j] = true
                q += intArrayOf(i, j, 1)
            }
    val (tx, ty) = target
    while (q.isNotEmpty()) {
        val (x, y, step) = q.removeFirst()
        if (x == tx && y == ty)
            return step
        for (i in dir.indices)
            if (1 shl i and grid[x][y] != 0) {
                val u = x + dir[i][0]
                val v = y + dir[i][1]
                if (u in 0 until n && v in 0 until m && !vis[u][v]) {
                    vis[u][v] = true
                    q += intArrayOf(u, v, step + 1)
                }
            }
    }
    return -1
}