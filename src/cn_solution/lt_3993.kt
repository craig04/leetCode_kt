package cn_solution

fun maximumValue(n: Int, s: Int, m: Int): Long {
    if (n == 1)
        return s + 0L
    return s + n / 2L * (m - 1) + 1
}