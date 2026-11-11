package cn_solution

private fun countMatchingSubarrays(nums: IntArray, pattern: IntArray): Int {
    val n = nums.size
    val m = pattern.size
    val a = IntArray(m + n)
    pattern.copyInto(a)
    a[m] = Int.MIN_VALUE
    for (i in 1 until n)
        a[m + i] = nums[i].compareTo(nums[i - 1])
    val size = a.size
    val len = IntArray(size)
    var l = 0
    var r = 0
    return (1 until size).count { i ->
        if (i <= r)
            len[i] = minOf(len[i - l], r - i + 1)
        while (i + len[i] < size && a[i + len[i]] == a[len[i]])
            len[i]++
        if (i + len[i] > r) {
            l = i
            r = i + len[i] - 1
        }
        len[i] == m
    }
}