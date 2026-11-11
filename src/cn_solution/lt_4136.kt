package cn_solution

fun minOperations(nums: IntArray): Int {
    val n = nums.size
    val p = IntArray(n) { it }
    fun find(x: Int): Int {
        if (p[x] != x)
            p[x] = find(p[x])
        return p[x]
    }

    val map = HashMap<Int, Int>()
    var idx = 0
    var ans = 0
    for (i in 0 until nums.size / 2) {
        val a = find(map.getOrPut(nums[i]) { idx++ })
        val b = find(map.getOrPut(nums[n - i - 1]) { idx++ })
        if (a != b) {
            p[a] = b
            ans++
        }
    }
    return ans
}