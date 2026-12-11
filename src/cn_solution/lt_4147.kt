package cn_solution

private fun extremumRatioSum(nums: IntArray): Double {
    val n = nums.size
    fun solve(l: Int, r: Int): Double {
        if (l == r)
            return 1.0
        val m = (l + r) shr 1
        var res = 0.0
        val len = r - m
        var x = Int.MIN_VALUE
        var y = Int.MAX_VALUE
        val max = DoubleArray(len + 1)
        val min = DoubleArray(len + 1)
        val div = DoubleArray(len + 1)
        for (i in m + 1..r) {
            val j = i - m
            x = maxOf(x, nums[i])
            y = minOf(y, nums[i])
            max[j] = max[j - 1] + x
            min[j] = min[j - 1] + 1.0 / y
            div[j] = div[j - 1] + 1.0 * x / y
        }
        x = Int.MIN_VALUE
        y = Int.MAX_VALUE
        var p = m
        var q = m
        for (i in m downTo l) {
            x = maxOf(x, nums[i])
            y = minOf(y, nums[i])
            while (p < r && nums[p + 1] <= x)
                p++
            while (q < r && nums[q + 1] >= y)
                q++
            val s = maxOf(p - m, q - m)
            val t = minOf(p - m, q - m)
            res += 1.0 * x / y * t
            if (p < q)
                res += (max[s] - max[t]) / y
            if (q < p)
                res += x * (min[s] - min[t])
            res += div[len] - div[s]
        }
        return res + solve(l, m) + solve(m + 1, r)
    }
    return solve(0, n - 1)
}