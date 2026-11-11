package cn_solution

fun smallestStringWithSwaps(s: String, pairs: List<List<Int>>): String {
    val n = s.length
    val p = IntArray(n) { it }
    fun find(x: Int): Int {
        if (p[x] != x)
            p[x] = find(p[x])
        return p[x]
    }
    for ((u, v) in pairs) {
        val x = find(u)
        val y = find(v)
        p[x] = y
    }
    val map = HashMap<Int, ArrayList<Int>>()
    for (i in 0 until n)
        map.getOrPut(find(i), ::ArrayList) += i
    val ans = CharArray(n)
    for (pos in map.values) {
        val asc = pos.sortedBy { s[it] }
        for (i in pos.indices)
            ans[pos[i]] = s[asc[i]]
    }
    return String(ans)
}