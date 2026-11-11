package cn_solution

import java.util.*

fun sortArray(nums: IntArray, pre: IntArray, cost: IntArray): Int {
    val n = nums.size
    val src = nums.asList()
    val dest = List(n) { it }
    val dist = hashMapOf(src to 0)
    val q = PriorityQueue<Pair<Int, List<Int>>> { a, b -> a.first - b.first }
    q += Pair(0, src)
    while (q.isNotEmpty()) {
        val (curr, a) = q.poll()
        if (a == dest)
            return curr
        if (curr > dist.getOrDefault(a, 0))
            continue
        for (i in pre.indices) {
            val next = curr + cost[i]
            val b = a.toIntArray().apply { reverse(0, pre[i]) }.asList()
            if (next < dist.getOrDefault(b, Int.MAX_VALUE)) {
                dist[b] = next
                q += Pair(next, b)
            }
        }
    }
    return -1
}