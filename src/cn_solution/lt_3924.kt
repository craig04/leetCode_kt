package cn_solution

fun minimumThreshold(n: Int, edges: Array<IntArray>, source: Int, target: Int, k: Int): Int {
    val g = Array(n) { ArrayList<IntArray>() }
    var max = 0
    for ((u, v, w) in edges) {
        g[u] += intArrayOf(v, w)
        g[v] += intArrayOf(u, w)
        max = maxOf(max, w)
    }
    var l = 0
    var r = max + 1
    while (l < r) {
        val m = (l + r) shr 1
        fun test(): Boolean {
            val dis = IntArray(n) { Int.MAX_VALUE }
            val q = ArrayDeque<IntArray>()
            dis[source] = 0
            q += intArrayOf(source, 0)
            while (q.isNotEmpty()) {
                val (u, s) = q.removeFirst()
                if (u == target)
                    return s <= k
                if (dis[u] < s)
                    continue
                for ((v, w) in g[u]) {
                    if (w <= m && s < dis[v]) {
                        dis[v] = s
                        q.addFirst(intArrayOf(v, s))
                    } else if (w > m && s + 1 < dis[v]) {
                        dis[v] = s + 1
                        q.addLast(intArrayOf(v, s + 1))
                    }
                }
            }
            return false
        }
        if (test())
            r = m
        else
            l = m + 1
    }
    return if (l == max + 1) -1 else l
}