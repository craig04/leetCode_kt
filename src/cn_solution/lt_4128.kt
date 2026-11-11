package cn_solution

fun rangeWeightedSum(nums: IntArray, queries: Array<IntArray>): List<Long> {
    val n = nums.size
    val arr = IntArray(n)
    val a = LongArray(n + 1)
    val b = LongArray(n + 1)
    fun update(i: Int, x: Int) {
        val diff = x - arr[i] + 0L
        var j = i + 1
        while (j <= n) {
            a[j] += diff
            b[j] += diff * (i + 1)
            j += j and -j
        }
        arr[i] = x
    }

    fun query(l: Int, r: Int): Long {
        var res = 0L
        var j = r + 1
        while (j > 0) {
            res += b[j] - l * a[j]
            j = j and (j - 1)
        }
        j = l
        while (j > 0) {
            res -= b[j] - l * a[j]
            j = j and (j - 1)
        }
        return res
    }
    for (i in 0 until n)
        update(i, nums[i])
    val ans = ArrayList<Long>()
    for ((type, x, y) in queries) {
        if (type == 1)
            update(x, y)
        else if (type == 2)
            ans += query(x, y)
    }
    return ans
}