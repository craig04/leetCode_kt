package cn_solution

fun secondHighest(s: String): Int {
    var a = '0' - 1
    var b = '0' - 1
    for (c in s) {
        if (c.isDigit()) {
            if (c > a) {
                b = a
                a = c
            } else if (c != a && c > b) {
                b = c
            }
        }
    }
    return b - '0'
}