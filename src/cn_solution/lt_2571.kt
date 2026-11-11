package cn_solution

private fun minOperations(n: Int): Int {
    var ans = 0
    var x = n
    while (x != 0) {
        val low = x and -x
        if (x shr 1 and low == 0)
            x -= low
        else
            x += low
        ans++
    }
    return ans
}