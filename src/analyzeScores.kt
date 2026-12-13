fun main() {
    val numArray: MutableList<Int> = mutableListOf(8, 5, 1, 3)
    val avarge = numArray.average()
    var countabove = 0
    var countbelow = 0
    var counteqaul = 0

    for (i in numArray) {
        if (i > avarge) {
            countabove++
        } else if (i < avarge) {
            countbelow++
        } else if (i.toDouble() == avarge) {
            counteqaul++
        }

    }
    print(" Above average: $countabove \n Below average: $countbelow \n Equal average: $counteqaul")
}
