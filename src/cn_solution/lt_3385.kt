package cn_solution

class EventManager(events: Array<IntArray>) {

    val map = events.associateTo(HashMap()) { (id, priority) -> id to priority }
    val q = events.mapTo(java.util.PriorityQueue { (x, a), (y, b) ->
        if (a == b) x - y else b - a
    }) { it }

    fun updatePriority(eventId: Int, newPriority: Int) {
        map[eventId] = newPriority
        q += intArrayOf(eventId, newPriority)
    }

    fun pollHighest(): Int {
        while (q.isNotEmpty()) {
            val (id, priority) = q.poll()
            if (map[id] == priority) {
                map.remove(id)
                return id
            }
        }
        return -1
    }
}