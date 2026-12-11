package cn_solution

fun kthDistinct(arr: Array<String>, k: Int): String {
    val cnt = arr.groupingBy { it }.eachCount()
    var idx = 0
    return arr.firstOrNull { cnt[it] == 1 && ++idx == k } ?: ""
}