package cn_solution

fun findFarmland(land: Array<IntArray>): Array<IntArray> {
    val ans = ArrayList<IntArray>()
    val n = land.size
    val m = land.first().size
    for (t in 0 until n)
        for (l in 0 until m) {
            if (land[t][l] == 0 ||
                t != 0 && land[t - 1][l] != 0 ||
                l != 0 && land[t][l - 1] != 0
            ) continue
            var b = t
            while (b + 1 != n && land[b + 1][l] == 1)
                b++
            var r = l
            while (r + 1 != m && land[b][r + 1] == 1)
                r++
            ans += intArrayOf(t, l, b, r)
        }
    return ans.toTypedArray()
}