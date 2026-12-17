// Iteration - 
//

// Sorting - 

// Extra Space - 

class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {

        val ret = mutableMapOf<Int,Int>()

        for(num in nums) {
            if(ret[num] == null) {
                ret.put(num, 1)
            } else {
                ret[num] = ret[num]!! + 1
            }
        }        

        return ret.entries
            .sortedByDescending { it.value }
            .take(k)
            .map { it.key }
            .toIntArray()
    }
}
