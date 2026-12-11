package cn_solution

fun mergeCharacters(s: String, k: Int): String {
    val ans = CharArray(s.length)
    var idx = 0
    val pos = IntArray(26) { Int.MIN_VALUE / 2 }
    for (c in s)
        if (idx - pos[c - 'a'] > k) {
            pos[c - 'a'] = idx
            ans[idx++] = c
        }
    return ans.concatToString(0, idx)
}