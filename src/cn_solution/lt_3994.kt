package cn_solution

fun minAdjacentSwaps(nums: IntArray, a: Int, b: Int): Int {
    var ans = 0L
    var max = 0
    var mid = 0
    for (i in nums.indices) {
        if (nums[i] < a)
            ans += max + mid
        else if (nums[i] > b)
            max++
        else {
            mid++
            ans += max
        }
    }
    return ans.mod(1000000007)
}