package cn_solution

class Solution_3883 {

    companion object {
        const val MAX = 5000
        val table = Array(51) { BooleanArray(MAX + 1) }

        init {
            for (x in 0..MAX) {
                var s = 0
                var t = x
                while (t != 0) {
                    s += t % 10
                    t /= 10
                }
                table[s][x] = true
            }
        }
    }

    fun countArrays(digitSum: IntArray): Int {
        val dp = IntArray(MAX + 1) { 1 }
        for (i in digitSum.indices) {
            val x = digitSum[i]
            var pre = 0
            for (j in 0..MAX) {
                if (table[x][j])
                    pre = (pre + dp[j]) % 1000000007
                dp[j] = pre
            }
        }
        return dp[MAX]
    }
}