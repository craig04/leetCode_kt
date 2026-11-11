package cn_solution

fun rearrangeString(s: String, x: Char, y: Char): String {
    val ans = CharArray(s.length)
    var i = 0
    var j = ans.lastIndex
    for (c in s)
        ans[if (c == x) j-- else i++] = c
    return String(ans)
}