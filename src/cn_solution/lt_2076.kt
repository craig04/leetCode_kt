package cn_solution

fun friendRequests(n: Int, restrictions: Array<IntArray>, requests: Array<IntArray>): BooleanArray {
    val p = IntArray(n) { it }
    fun find(x: Int): Int {
        if (p[x] != x)
            p[x] = find(p[x])
        return p[x]
    }

    val ban = Array(n) { HashSet<Int>() }
    for ((x, y) in restrictions) {
        ban[x] += y
        ban[y] += x
    }
    val ans = BooleanArray(requests.size)
    for (i in requests.indices) {
        val (u, v) = requests[i]
        var x = find(u)
        var y = find(v)
        if (x == y) {
            ans[i] = true
        } else if (x !in ban[y]) {
            ans[i] = true
            if (ban[x].size < ban[y].size) {
                val z = x
                x = y
                y = z
            }
            for (s in ban[y]) {
                ban[x] += s
                ban[s] -= y
                ban[s] += x
            }
            ban[y].clear()
            p[y] = x
        }
    }
    return ans
}