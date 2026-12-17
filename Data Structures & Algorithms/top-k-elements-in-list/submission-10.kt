// Bucket sort: O(n) time, O(n) space

class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val freq = HashMap<Int, Int>()
        for (n in nums) freq.merge(n, 1, Int::plus)

        // index = frequency, value = numbers with that frequency
        val buckets = arrayOfNulls<MutableList<Int>>(nums.size + 1)
        for ((num, count) in freq) {
            val bucket = buckets[count] ?: mutableListOf<Int>().also { buckets[count] = it }
            bucket.add(num)
        }

        val result = IntArray(k)
        var i = 0
        var count = nums.size
        while (i < k) {
            for (num in buckets[count].orEmpty()) {
                result[i++] = num
                if (i == k) break
            }
            count--
        }
        return result
    }
}