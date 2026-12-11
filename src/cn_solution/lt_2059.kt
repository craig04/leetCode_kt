package cn_solution

fun minimumOperations(nums: IntArray, start: Int, goal: Int): Int {
    val vis = BooleanArray(1001)
    val q = ArrayDeque<IntArray>()
    vis[start] = true
    q += intArrayOf(start, 0)
    while (q.isNotEmpty()) {
        val (x, s) = q.removeFirst()
        for (num in nums) {
            for (y in intArrayOf(x - num, x + num, x xor num)) {
                if (y == goal)
                    return s + 1
                if (y in vis.indices && !vis[y]) {
                    vis[y] = true
                    q += intArrayOf(y, s + 1)
                }
            }
        }
    }
    return -1
}