package cn_solution

fun balancedSplits(s: String, queries: Array<String>): IntArray {
    val n = s.length
    val pre = IntArray(n + 1)
    val suf = IntArray(n + 1)
    for (i in 0 until n) {
        val j = n - i - 1
        pre[i + 1] = 1.shl(s[i] - 'a').or(pre[i])
        suf[j] = 1.shl(s[j] - 'a').or(suf[j + 1])
    }
    return IntArray(queries.size) {
        val q = queries[it]
        val mask = 2.shl(q[1] - 'a') - 1.shl(q[0] - 'a')
        var l = 1
        var r = n - 1
        while (l != r) {
            val m = (l + r) shr 1
            if (pre[m].and(mask).countOneBits() -
                suf[m].and(mask).countOneBits() < 0
            )
                l = m + 1
            else
                r = m
        }
        if (pre[l].and(mask).countOneBits() ==
            suf[l].and(mask).countOneBits()
        ) l - 1 else -1
    }
}