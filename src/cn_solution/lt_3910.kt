package cn_solution

fun evenSumSubgraphs(nums: IntArray, edges: Array<IntArray>): Int {
    val n = nums.size
    val g = Array(n) { ArrayList<Int>() }
    for ((u, v) in edges) {
        g[u] += v
        g[v] += u
    }
    val sum = nums.indices.fold(0) { res, i -> nums[i].shl(i).or(res) }
    return (1 until 1.shl(n)).count { subset ->
        if (sum.and(subset).countOneBits() % 2 == 1)
            return@count false
        var left = subset
        fun dfs(u: Int) {
            left = 1.shl(u).xor(left)
            for (v in g[u])
                if (1.shl(v).and(left) != 0)
                    dfs(v)
        }
        dfs(subset.countTrailingZeroBits())
        left == 0
    }
}