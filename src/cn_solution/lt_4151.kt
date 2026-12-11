package cn_solution

private fun extremumRatioSum(nums: IntArray): Long {
    val n = nums.size
    var upper = 0
    val left = IntArray(n) { -1 }
    val right = IntArray(n) { n }
    val s = arrayListOf(-1)
    for (i in 0 until n) {
        val x = nums[i]
        upper = maxOf(upper, x)
        while (s.size != 1 && nums[s.last()] > x)
            right[s.removeLast()] = i
        left[i] = s.last()
        s += i
    }
    val a = IntArray(4 * n + 5)
    fun init(i: Int, l: Int, r: Int) {
        if (l == r) {
            a[i] = nums[l]
            return
        }
        val m = (l + r) shr 1
        val j = i * 2 + 1
        val k = i * 2 + 2
        init(j, l, m)
        init(k, m + 1, r)
        a[i] = maxOf(a[j], a[k])
    }
    init(0, 0, n - 1)
    fun first(i: Int, l: Int, r: Int, ql: Int, qr: Int, x: Int): Int {
        if (r < ql || l > qr || a[i] < x)
            return qr + 1
        if (l == r)
            return l
        val m = (l + r) shr 1
        var res = first(i * 2 + 1, l, m, ql, qr, x)
        if (res > qr)
            res = first(i * 2 + 2, m + 1, r, ql, qr, x)
        return res
    }

    fun last(i: Int, l: Int, r: Int, ql: Int, qr: Int, x: Int): Int {
        if (r < ql || l > qr || a[i] < x)
            return ql - 1
        if (l == r)
            return l
        val m = (l + r) shr 1
        var res = last(i * 2 + 2, m + 1, r, ql, qr, x)
        if (res < ql)
            res = last(i * 2 + 1, l, m, ql, qr, x)
        return res
    }

    var ans = 0L
    for (i in 0 until n) {
        val x = nums[i]
        val l = left[i]
        val r = right[i]
        ans += (0L + i - l) * (r - i) * (upper / x)
        for (t in 2..upper / x) {
            val p = last(0, 0, n - 1, l + 1, i, t * x)
            val q = first(0, 0, n - 1, i, r - 1, t * x)
            ans -= (0L + i - p) * (q - i)
        }
    }
    return ans
}