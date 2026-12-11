package cn_solution

fun minEnergy(n: Int, brightness: Int, intervals: Array<IntArray>): Long {
    intervals.sortWith { (a), (b) -> a - b }
    val m = intervals.size
    var i = 0
    var on = 0
    while (i != m) {
        var (s, e) = intervals[i]
        var j = i + 1
        while (j != m && intervals[j][0] <= e)
            e = maxOf(e, intervals[j++][1])
        on += e - s + 1
        i = j
    }
    return (brightness + 2L) / 3 * on
}