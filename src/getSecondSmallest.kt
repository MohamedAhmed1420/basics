fun main() {
    val numArray: MutableList<Int> = mutableListOf(1, 9, 0, 5, 0, 2)

    val getSecondSmallest = getSecondSmallest(numArray)
    println(getSecondSmallest)
//    numArray.remove(numArray.min())
//    print(numArray.min())
}

fun getSecondSmallest(numArray: MutableList<Int>): Int {
    val min = numArray.min()
    var secondSmallest = numArray.max()
    for (i in numArray.indices) {
        val current = numArray[i]
        if (current > min && current < secondSmallest) {
            secondSmallest = current
        }
    }
    return secondSmallest
}