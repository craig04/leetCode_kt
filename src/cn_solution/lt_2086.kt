package cn_solution

fun minimumBuckets(hamsters: String): Int {
    val n = hamsters.length
    var pre = -2
    var ans = 0
    for (i in 0 until n)
        if (hamsters[i] == '.' || pre == i - 1)
            continue
        else if (i != n - 1 && hamsters[i + 1] == '.') {
            ans++
            pre = i + 1
        } else if (i == 0 || hamsters[i - 1] == 'H')
            return -1
        else
            ans++
    return ans
}