package cn_solution

class Solution_3850 {

    companion object {
        val cnt = Array(7) { IntArray(3) }

        init {
            val basics = intArrayOf(2, 0, 3, 1, 4, 0, 4, 0, 5, 2, 6, 0, 6, 1)
            for (i in basics.indices.step(2))
                cnt[basics[i]][basics[i + 1]]++
        }
    }

    fun countSequences(nums: IntArray, k: Long): Int {
        val dest = IntArray(3)
        val fact = intArrayOf(2, 3, 5)
        var t = k
        for (i in fact.indices)
            while (t % fact[i] == 0L) {
                t /= fact[i]
                dest[i]++
            }
        if (t != 1L)
            return 0
        val n = nums.size
        val offset = n * 2
        fun key(i: Int, a: Int, b: Int, c: Int): Int {
            return i.shl(21) + (a + offset).shl(14) + (b + offset).shl(7) + c
        }

        val map = HashMap<Int, Int>()
        fun dfs(i: Int, a: Int, b: Int, c: Int): Int {
            if (i == n)
                return if (a == 0 && b == 0 && c == 0) 1 else 0
            return map.getOrPut(key(i, a, b, c)) {
                val (x, y, z) = cnt[nums[i]]
                dfs(i + 1, a, b, c) + dfs(i + 1, a + x, b + y, c + z) + dfs(i + 1, a - x, b - y, c - z)
            }
        }
        return dfs(0, dest[0], dest[1], dest[2])
    }
}