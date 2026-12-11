package cn_solution

fun consecutiveSetBits(n: Int): Boolean {
    return (n shr 1 and n).countOneBits() == 1
}