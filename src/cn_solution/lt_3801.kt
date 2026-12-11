package cn_solution

import kotlin.math.abs

fun minMergeCost(lists: Array<IntArray>): Long {
    val n = lists.size
    val u = 1 shl n
    val merge = Array(u) { IntArray(0) }
    for (s in 1 until u) {
        val x = s.countTrailingZeroBits()
        val t = s and (s - 1)
        val a = lists[x]
        val b = merge[t]
        merge[s] = IntArray(a.size + b.size)
        var i = 0
        var j = 0
        var k = 0
        while (i != a.size || j != b.size) {
            merge[s][k++] = if (j == b.size || i != a.size && a[i] < b[j])
                a[i++]
            else
                b[j++]
        }
    }
    val dp = LongArray(u)
    for (i in 1 until u) {
        var s = (i - 1) and i
        if (s == 0)
            continue
        dp[i] = Long.MAX_VALUE
        while (s != 0) {
            val t = i xor s
            val a = merge[s]
            val b = merge[t]
            val x = a.size
            val y = b.size
            dp[i] = minOf(dp[i], dp[s] + dp[t] + x + y + abs(a[(x - 1) / 2] - b[(y - 1) / 2]))
            s = (s - 1) and i
        }
    }
    return dp[u - 1]
}