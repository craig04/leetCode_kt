package cn_solution

fun subArrayRanges(nums: IntArray): Long {
    fun solve(): Long {
        val n = nums.size
        val q = ArrayDeque<Int>()
        var res = 0L
        q.addLast(-1)
        for (i in 0..n) {
            while (q.size != 1 && (i == n || nums[i] >= nums[q.last()])) {
                val j = q.removeLast()
                val k = q.last()
                res += (i - j + 0L) * (j - k) * nums[j]
            }
            q.addLast(i)
        }
        return res
    }

    val max = solve()
    for (i in nums.indices)
        nums[i] = -nums[i]
    return max + solve()
}