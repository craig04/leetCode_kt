package cn_solution

fun nthUglyNumber(n: Int, a: Int, b: Int, c: Int): Int {
    fun gcd(a: Long, b: Long): Long = if (b == 0L) a else gcd(b, a % b)
    fun lcm(a: Long, b: Long): Long = a * b / gcd(a, b)
    val (x, y, z) = longArrayOf(a + 0L, b + 0L, c + 0L)
    val ab = lcm(x, y)
    val bc = lcm(y, z)
    val ca = lcm(z, x)
    val abc = lcm(x, bc)
    var l = 1L
    var r = minOf(minOf(x, y, z) * n, 2000000000)
    while (l != r) {
        val m = (l + r) shr 1
        val cnt = m / abc - m / ab - m / bc - m / ca + m / a + m / b + m / c
        if (cnt >= n)
            r = m
        else
            l = m + 1
    }
    return l.toInt()
}