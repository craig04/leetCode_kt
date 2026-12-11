package cn_solution

fun minCost(nums1: IntArray, nums2: IntArray): Int {
    val cnt = IntArray(80001)
    for (i in nums1.indices) {
        cnt[nums1[i]]++
        cnt[nums2[i]]--
    }
    return cnt.sumOf {
        if (it and 1 == 1)
            return -1
        if (it > 0) it / 2 else 0
    }
}