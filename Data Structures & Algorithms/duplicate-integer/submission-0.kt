// Iteration
//  O(n^2)

// Sorting
//  O(nlogn)

// Extra space
// O(n)




class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val map = mutableMapOf<Int,Int>()

        for(num in nums) {
            val count = map.getOrDefault(num, 0) + 1
            if(count > 1) return true
            map[num] = count
        }

        return false;
    }
}
