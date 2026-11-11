package cn_solution

fun countValidStrings(n: Int, k: Int): Int {
    val modulo = 1000000007
    fun pow(x: Int, t: Int): Long {
        var res = 1L
        var mul = x + 0L
        var pow = t
        while (pow != 0) {
            if (pow and 1 == 1)
                res = res * mul % modulo
            mul = mul * mul % modulo
            pow = pow shr 1
        }
        return res
    }
    return (pow(26, k) * pow(25, n - k)).mod(modulo)
}