package cn_solution

fun possiblyEquals(s1: String, s2: String): Boolean {
    val bias = 999
    val n = s1.length
    val m = s2.length
    val vis = Array(n + 1) { Array(m + 1) { BooleanArray(bias * 2 + 1) } }
    fun dfs(i: Int, j: Int, diff: Int): Boolean {
        if (i == n && j == m)
            return diff == 0
        if (vis[i][j][diff + bias])
            return false
        vis[i][j][diff + bias] = true
        return when {
            i != n && s1[i].isDigit() -> {
                var k = i
                var len = 0
                while (k != n && s1[k].isDigit()) {
                    len = s1[k] - '0' + len * 10
                    if (dfs(++k, j, diff + len))
                        return true
                }
                false
            }
            j != m && s2[j].isDigit() -> {
                var k = j
                var len = 0
                while (k != m && s2[k].isDigit()) {
                    len = s2[k] - '0' + len * 10
                    if (dfs(i, ++k, diff - len))
                        return true
                }
                false
            }
            diff > 0 -> j != m && dfs(i, j + 1, diff - 1)
            diff < 0 -> i != n && dfs(i + 1, j, diff + 1)
            else -> i != n && j != m && s1[i] == s2[j] && dfs(i + 1, j + 1, diff)
        }
    }
    return dfs(0, 0, 0)
}