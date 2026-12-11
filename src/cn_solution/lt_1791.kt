package cn_solution

fun findCenter(edges: Array<IntArray>): Int {
    val (a, b) = edges[0]
    return if (a in edges[1]) a else b
}