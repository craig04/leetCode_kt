package cn_solution

class Solution_3821 {

    companion object {
        val c = Array(51) { LongArray(51) }

        init {
            for (i in c.indices) {
                c[i][0] = 1
                for (j in 1..i)
                    c[i][j] = c[i - 1][j] + c[i - 1][j - 1]
            }
        }
    }

    fun nthSmallest(n: Long, k: Int): Long {
        var ans = 0L
        var bit = k
        var idx = n
        for (i in 50 downTo 0) {
            if (c[i][bit] >= idx)
                continue
            ans = 1L shl i or ans
            idx -= c[i][bit--]
        }
        return ans
    }
}