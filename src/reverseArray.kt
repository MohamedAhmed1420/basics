    fun main() {
        val numArray: MutableList<Int> = mutableListOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
        println(reverse(numArray))
       // print(numArray.reversed().joinToString(" "))
    }
    fun reverse(a: MutableList<Int>): String {
        val n = a.size
        for (i in 0 until n/2) {
            val temp = a[i]
            a[i] = a[n - i - 1]
            a[n - i - 1] = temp
        }
        return a.joinToString(" ")
    }