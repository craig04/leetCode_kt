package cn_solution

fun validDigit(n: Int, x: Int): Boolean {
    var res = false
    var m = n
    while (m >= 10) {
        if (m % 10 == x)
            res = true
        m /= 10
    }
    return res && m != x
}