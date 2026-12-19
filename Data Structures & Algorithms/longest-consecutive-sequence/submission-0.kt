// Sorting - O(nlogn)

// ExtraSpace - O(n) space and time complexity

class Solution {
    fun longestConsecutive(nums: IntArray): Int {
        val set = nums.toHashSet()
        var best = 0

        for (num in set) {
            if (num - 1 !in set) {
                var current = num
                var length = 1
                while (current + 1 in set) {
                    current++
                    length++
                }
                best = maxOf(best, length)
            }
        }
        return best
    }
}
