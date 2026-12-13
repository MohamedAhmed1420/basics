fun main() {
    val numArray: MutableList<Int> = mutableListOf(40, 55, 70, 58)
    println(assignGrade(numArray))
}

fun assignGrade(numArray: MutableList<Int>) {
    val bestScore = numArray.max()
    numArray.forEachIndexed { index, score ->
        val grade = when {
            score >= bestScore - 10 -> "A"
            score >= bestScore - 20 -> "B"
            score >= bestScore - 30 -> "C"
            score >= bestScore - 40 -> "D"
            else -> "F"
        }
        println("Student ${index + 1} score is $score and grade is $grade")
    }
}