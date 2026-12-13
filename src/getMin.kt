import sun.management.MemoryUsageCompositeData.getMax
import javax.management.openmbean.CompositeData

fun main() {
    val numArray: MutableList<Int> = mutableListOf(5, 2, 3, 8, 6)
    val min = getMin(numArray)

    println(min)

    //print(numArray.min())

}

fun getMin(nums: MutableList<Int>): Int {
    var min = nums[0]
    for (i in 1..<nums.size) {
        if (nums[i] > nums[i - 1]) {

            min = nums[i]
        }
    }
    return min
}