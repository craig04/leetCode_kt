package cn_solution

fun reversePrefix(s: String, k: Int): String {
    return s.take(k).reversed() + s.drop(k)
}