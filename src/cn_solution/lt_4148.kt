package cn_solution

fun calculateScore(word: String, chars: String, limits: IntArray): Int {
    val cnt = IntArray(26)
    for (c in word)
        cnt[c - 'a']++
    return chars.indices.sumOf { minOf(limits[it], cnt[chars[it] - 'a']) }
}