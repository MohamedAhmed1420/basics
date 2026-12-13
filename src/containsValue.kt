fun main() {
    val numArray: MutableList<Int> = mutableListOf(8, 0, 1, 5)
    val num: Int? = readln().trim().toIntOrNull()

    val found = containsNumber(numArray, num)
    println(if (found) "yes" else "no")

//    built-in function
//    if (numArray.contains(num)) {
//        print("yes")
//    } else {
//        print("no")
//    }
}

fun containsNumber(numArray: MutableList<Int>, num: Int?): Boolean {
    if (num == null) return false

    for (number in numArray) {
        if (number == num) {
            return true
        }
    }

    return false
}