fun main() {
    val numArray: MutableList<Int> = mutableListOf(1, 2, 3, 1, 3, 6)
    println(countOccurrences(numArray))
}

fun countOccurrences(numArray: List<Int>): String {
    val counts = mutableMapOf<Int, Int>()
    for (num in numArray) {
        counts[num] = counts.getOrDefault(num, 0) + 1
    }
    return counts.entries.joinToString("\n") { (number, count) ->
        "$number->$count"
    }
}