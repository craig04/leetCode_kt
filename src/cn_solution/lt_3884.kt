package cn_solution

fun firstMatchingIndex(s: String): Int {
    val n = s.lastIndex
    return (0..n / 2).indexOfFirst { s[it] == s[n - it] }
}