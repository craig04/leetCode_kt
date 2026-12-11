package cn_solution

fun findMaxVal(n: Int, restrictions: Array<IntArray>, diff: IntArray): Int {
    val rest = IntArray(n) { Int.MAX_VALUE }
    for ((idx, value) in restrictions)
        rest[idx] = value
    val x = IntArray(n)
    for (i in 1 until n)
        x[i] = minOf(x[i - 1] + diff[i - 1], rest[i])
    val y = IntArray(n)
    y[n - 1] = minOf(rest[n - 1], Int.MAX_VALUE / 2)
    for (i in n - 2 downTo 0)
        y[i] = minOf(y[i + 1] + diff[i], rest[i])
    return (0 until n).maxOf { minOf(x[it], y[it]) }
}