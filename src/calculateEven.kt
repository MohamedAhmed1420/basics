fun main() {
    val numArray: MutableList<Int> = mutableListOf(1, 4, 2, 5, -1, 8)
    println(calculateEven(numArray))
}

fun calculateEven(numArray: MutableList<Int>): Int {
    var result: Int = 0
    for (i in numArray) {
        if (i % 2 == 0) {
            result += i
        }
    }
    return result
}