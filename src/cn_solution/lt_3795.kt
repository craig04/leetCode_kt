package cn_solution

fun minLength(nums: IntArray, k: Int): Int {
    val map = HashMap<Int, Int>()
    var sum = 0
    var i = 0
    var ans = Int.MAX_VALUE
    for (j in nums.indices) {
        if (map.merge(nums[j], 1, Int::plus) == 1)
            sum += nums[j]
        if (sum < k)
            continue
        while (sum >= k)
            if (map.merge(nums[i++], -1, Int::plus) == 0)
                sum -= nums[i - 1]
        ans = minOf(ans, j - i + 2)
    }
    return if (ans == Int.MAX_VALUE) -1 else ans
}