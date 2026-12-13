
fun main() {
    val numArray: MutableList<Int> = mutableListOf(1, 0, 3, 6, 2, 5)

    print(selectionSort(numArray))

}
fun selectionSort(array: MutableList<Int>): MutableList<Int> {
    for (i in array.indices) {
        var minIndex = i
        for (j in i + 1..<array.size) {
            if (array[j] < array[minIndex]) {
                minIndex = j
            }
        }
        val temp = array[i]
        array[i] = array[minIndex]
        array[minIndex] = temp
    }
    return array

}