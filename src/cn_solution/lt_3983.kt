package cn_solution

fun canMakeSubsequence(s: String, t: String): Boolean {
    val n = s.length
    val m = t.length
    if (n > m)
        return false
    val pre = IntArray(m + 1)
    var i = 0
    for (j in 0 until m) {
        if (i < n && s[i] == t[j])
            i++
        pre[j + 1] = i
    }
    val suf = IntArray(m + 1)
    i = n - 1
    for (j in t.indices.reversed()) {
        if (i >= 0 && s[i] == t[j])
            i--
        suf[m - j] = n - 1 - i
    }
    return (0 until m).any { pre[it] + suf[m - 1 - it] >= n - 1 }
}