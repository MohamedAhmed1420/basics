
fun main() {
    val numArray: MutableList<Int> = mutableListOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2)

    val distinctNum= numArray.distinct().size
    print("The number of distinct numbers is $distinctNum \n")
    val distinctArray=numArray.distinct()
    print("The distinct numbers are: ${distinctArray.joinToString()}")
}
