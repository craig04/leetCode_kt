package cn_solution

fun maxScore(events: Array<IntArray>, transitionCost: Array<IntArray>, decay: IntArray): Long {
    val n = events.size
    val inf = Long.MIN_VALUE / 2
    var pre = Array(3) { LongArray(n) { inf } }
    var cur = Array(3) { LongArray(n) }
    for (t in 0 until 3)
        pre[t][0] = 0L + events[0][t]
    for (i in 1 until n) {
        cur.forEach { it.fill(inf) }
        val best = LongArray(3) { pre[it].max() }
        for (s in 0 until 3) {
            val earn = events[i][s]
            for (t in 0 until 3)
                if (s != t)
                    cur[s][0] = maxOf(cur[s][0], best[t] + earn - transitionCost[t][s])
            for (k in 1..i)
                cur[s][k] = maxOf(cur[s][k], pre[s][k - 1] + earn - 1L * decay[s] * k)
        }
        val tmp = cur
        cur = pre
        pre = tmp
    }
    return pre.maxOf { it.max() }
}
