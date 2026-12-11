package cn_solution

fun hitBricks(grid: Array<IntArray>, hits: Array<IntArray>): IntArray {
    val dir = intArrayOf(-1, 0, 0, -1, 0, 1, 1, 0)
    val n = grid.size
    val m = grid.first().size
    val top = n * m
    val fa = IntArray(top + 1) { it }
    val sz = IntArray(top + 1) { 1 }
    fun find(x: Int): Int {
        if (fa[x] != x)
            fa[x] = find(fa[x])
        return fa[x]
    }

    fun union(x: Int, y: Int) {
        val a = find(x)
        val b = find(y)
        if (a != b) {
            fa[a] = b
            sz[b] += sz[a]
        }
    }

    fun size(x: Int) = sz[find(x)]

    val stat = Array(n) { grid[it].copyOf() }
    for ((x, y) in hits)
        stat[x][y] = 0
    for (x in 0 until n)
        for (y in 0 until m)
            if (stat[x][y] == 1) {
                val pos = x * m + y
                if (x == 0)
                    union(pos, top)
                if (x != 0 && stat[x - 1][y] == 1)
                    union(pos, pos - m)
                if (y != 0 && stat[x][y - 1] == 1)
                    union(pos, pos - 1)
            }
    val ans = IntArray(hits.size)
    for (i in hits.indices.reversed()) {
        val (x, y) = hits[i]
        if (grid[x][y] == 0)
            continue
        stat[x][y] = 1
        val pre = size(top)
        val pos = x * m + y
        if (x == 0)
            union(pos, top)
        for (t in dir.indices.step(2)) {
            val u = x + dir[t]
            val v = y + dir[t + 1]
            if (u in 0 until n && v in 0 until m && stat[u][v] == 1)
                union(pos, u * m + v)
        }
        ans[i] = maxOf(size(top) - pre - 1, 0)
    }
    return ans
}