package cn_solution

fun maximumSetSize(nums1: IntArray, nums2: IntArray): Int {
    val n = nums1.size
    val m = n / 2
    val set1 = nums1.toHashSet()
    val set2 = nums2.toHashSet()
    val same = set1.count(set2::contains)
    val uni1 = minOf(m, set1.size - same)
    val uni2 = minOf(m, set2.size - same)
    return minOf(n, uni1 + uni2 + same)
}